# this file is @generated
import typing as t

from ..serialization import StrEnum


class PortForwardEndReason(StrEnum):
    """Why a port-forward session ended."""

    CLIENT = "client"
    UPSTREAM = "upstream"
    TOKEN_EXPIRED = "token_expired"
    ACCESS_REVOKED = "access_revoked"
    QUARANTINED = "quarantined"
    TARGET_GONE = "target_gone"
    IDLE = "idle"
    MAX_DURATION = "max_duration"
    SHUTDOWN = "shutdown"
    DIAL_FAILED = "dial_failed"
    LOST = "lost"
    ERROR = "error"


PortForwardEndReasonLiteral: t.TypeAlias = t.Literal[
    "client",
    "upstream",
    "token_expired",
    "access_revoked",
    "quarantined",
    "target_gone",
    "idle",
    "max_duration",
    "shutdown",
    "dial_failed",
    "lost",
    "error",
]
"""The values of :class:`PortForwardEndReason`, which arguments take as plain strings too."""
