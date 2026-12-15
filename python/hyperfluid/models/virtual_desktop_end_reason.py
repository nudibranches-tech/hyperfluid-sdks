# this file is @generated
import typing as t

from ..serialization import StrEnum


class VirtualDesktopEndReason(StrEnum):
    """Why a virtual desktop session ended."""

    GATEWAY_ENDED = "gateway_ended"
    GATEWAY_LOST = "gateway_lost"
    NEVER_STARTED = "never_started"
    CONCURRENT_START = "concurrent_start"
    REVOKED = "revoked"
    HOST_ENDED = "host_ended"
    HOST_LOST = "host_lost"
    TAKEN_OVER = "taken_over"


VirtualDesktopEndReasonLiteral: t.TypeAlias = t.Literal[
    "gateway_ended",
    "gateway_lost",
    "never_started",
    "concurrent_start",
    "revoked",
    "host_ended",
    "host_lost",
    "taken_over",
]
"""The values of :class:`VirtualDesktopEndReason`, which arguments take as plain strings too."""
