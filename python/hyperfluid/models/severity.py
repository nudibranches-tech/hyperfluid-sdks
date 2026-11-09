# this file is @generated
import typing as t

from ..serialization import StrEnum


class Severity(StrEnum):
    """Finding severity, ordered so `>=` means "at least as severe"."""

    UNKNOWN = "unknown"
    LOW = "low"
    MEDIUM = "medium"
    HIGH = "high"
    CRITICAL = "critical"


SeverityLiteral: t.TypeAlias = t.Literal["unknown", "low", "medium", "high", "critical"]
"""The values of :class:`Severity`, which arguments take as plain strings too."""
