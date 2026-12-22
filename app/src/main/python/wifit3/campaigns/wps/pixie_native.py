"""pixiewps as a bundled native library, called through ctypes.

The pure-Python port in this package is correct but roughly twenty times
slower than the C original for the same 10,000-value sweeps, which made the
Realtek (RTL819x) search take minutes on a phone where OneShot takes seconds.
``libpixie_crack.so`` is the unmodified pixiewps cracker (see ``native/``)
with a tiny exported entry point, so the phone now runs exactly the code
OneShot does: same mode order, same forward-Ralink fallback, same threaded
RTL819x timestamp search.

If the library is missing (unsupported ABI, a host-side test run, an old
install) :func:`crack` returns ``None`` and the caller falls back to the
Python implementation.
"""

from __future__ import annotations

import ctypes
import os
from typing import Dict, Optional

# pd_crack() mode codes: pixiewps modes 1-5 plus the app's two fixed-secret
# cases, which pixiewps only has as part of its auto sequence.
_MODES: Dict[str, int] = {
    "ralink": 1,
    "ecos": 2,
    "rtl819x": 3,
    "null": 6,
    "static": 7,
}

_SIZES = {
    "pke": 192,
    "pkr": 192,
    "e_hash1": 32,
    "e_hash2": 32,
    "e_nonce": 16,
    "authkey": 32,
}

_fn = None
_state = "new"
_keep = []


def _app_lib_dir() -> str:
    """The directory the app's own native libraries are loaded from.

    Chaquopy's ``libpython3.x.so`` lives there too, so the loaded-module list
    names the directory even when ``dlopen`` by bare soname is not enough.
    """
    try:
        with open("/proc/self/maps", "r", errors="replace") as fh:
            for line in fh:
                if "libpython" not in line or ".so" not in line:
                    continue
                path = line.rsplit(" ", 1)[-1].strip()
                if path.startswith("/"):
                    return os.path.dirname(path)
    except OSError:
        pass
    return ""


def _bind(lib):
    """Attach the pd_crack signature to a loaded library, or None if absent."""
    fn = getattr(lib, "pd_crack", None)
    if fn is None:
        return None
    fn.restype = ctypes.c_int
    fn.argtypes = (
        [ctypes.c_char_p] * 6
        + [ctypes.c_int] * 3
        + [ctypes.c_char_p, ctypes.c_int, ctypes.c_char_p, ctypes.c_int]
    )
    return fn


def _load():
    global _fn, _state
    if _state != "new":
        return _fn
    _state = "failed"
    names = ["libpixie_crack.so"]
    lib_dir = _app_lib_dir()
    if lib_dir:
        names.insert(0, os.path.join(lib_dir, "libpixie_crack.so"))
    for name in names:
        try:
            lib = ctypes.CDLL(name)
        except OSError:
            continue
        fn = _bind(lib)
        if fn is None:
            continue
        _keep.append(lib)
        _fn = fn
        _state = "ok"
        return fn
    return None


def available() -> bool:
    """True when the bundled pixiewps library can be loaded."""
    return _load() is not None


def crack(pke: bytes, pkr: bytes, e_hash1: bytes, e_hash2: bytes,
          e_nonce: bytes, authkey: bytes, mode: str,
          deep: bool = False) -> Optional[dict]:
    """Run one pixiewps mode.

    Returns ``{"found": bool, "pin": str|None, "mode": str}``; ``None`` means
    "the native library is unavailable or refused", so the caller should use
    the Python path instead.  A found empty device password is ``pin == ""``.
    """
    fn = _load()
    if fn is None:
        return None
    code = _MODES.get(mode)
    if code is None:
        return None
    fields = {"pke": pke, "pkr": pkr, "e_hash1": e_hash1, "e_hash2": e_hash2,
              "e_nonce": e_nonce, "authkey": authkey}
    for name, size in _SIZES.items():
        value = fields[name]
        if not isinstance(value, (bytes, bytearray)) or len(value) != size:
            return None
    pin = ctypes.create_string_buffer(16)
    label = ctypes.create_string_buffer(16)
    try:
        rc = fn(pke, pkr, e_hash1, e_hash2, e_nonce, authkey, code,
                1 if deep else 0, 0, pin, 16, label, 16)
    except Exception:  # pragma: no cover - a broken .so must not kill the attack
        return None
    if rc < 0:
        return None
    if rc == 0:
        return {"found": False, "pin": None, "mode": mode}
    return {
        "found": True,
        "pin": pin.value.decode("ascii", "replace"),
        "mode": label.value.decode("ascii", "replace") or mode,
    }
