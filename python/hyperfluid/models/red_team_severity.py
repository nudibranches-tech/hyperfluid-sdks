# this file is @generated
import typing as t

from ..serialization import StrEnum


class RedTeamSeverity(StrEnum):
    """The five-step scale of `report-schema.json`, ordered."""

    INFORMATIONAL = "informational"
    LOW = "low"
    MEDIUM = "medium"
    HIGH = "high"
    CRITICAL = "critical"


RedTeamSeverityLiteral: t.TypeAlias = t.Literal[
    "informational", "low", "medium", "high", "critical"
]
"""The values of :class:`RedTeamSeverity`, which arguments take as plain strings too."""
