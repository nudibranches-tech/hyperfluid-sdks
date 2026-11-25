# this file is @generated
import typing as t

from ..serialization import StrEnum


class CollectorState(StrEnum):
    """Whether the map can be trusted to be complete."""

    HEALTHY = "healthy"
    DISABLED = "disabled"
    PENDING = "pending"
    UNAVAILABLE = "unavailable"
    STALE = "stale"


CollectorStateLiteral: t.TypeAlias = t.Literal[
    "healthy", "disabled", "pending", "unavailable", "stale"
]
"""The values of :class:`CollectorState`, which arguments take as plain strings too."""
