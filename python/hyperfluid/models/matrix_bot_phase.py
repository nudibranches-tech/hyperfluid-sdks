# this file is @generated
import typing as t

from ..serialization import StrEnum


class MatrixBotPhase(StrEnum):
    """Where a bot's notifier stands."""

    PENDING = "pending"
    CONNECTING = "connecting"
    CONNECTED = "connected"
    NEEDS_LOGIN = "needs_login"
    DEGRADED = "degraded"
    DISABLED = "disabled"
    UNKNOWN = "unknown"


MatrixBotPhaseLiteral: t.TypeAlias = t.Literal[
    "pending",
    "connecting",
    "connected",
    "needs_login",
    "degraded",
    "disabled",
    "unknown",
]
"""The values of :class:`MatrixBotPhase`, which arguments take as plain strings too."""
