# this file is @generated
import typing as t

from ..serialization import StrEnum


class PreviewPosture(StrEnum):
    """What audit mode does to the workstation preview proxy.

    The preview forwards arbitrary HTTP and WebSocket traffic to any
    non-reserved port a user listens on, so a `ttyd` on :8080 is a terminal the
    console tap never sees. An audit mode that ignores that is theatre, so the
    posture is an explicit, recorded decision rather than an oversight."""

    ALLOW = "allow"
    RECORD = "record"
    BLOCK = "block"


PreviewPostureLiteral: t.TypeAlias = t.Literal["allow", "record", "block"]
"""The values of :class:`PreviewPosture`, which arguments take as plain strings too."""
