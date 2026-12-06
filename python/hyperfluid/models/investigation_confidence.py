# this file is @generated
import typing as t

from ..serialization import StrEnum


class InvestigationConfidence(StrEnum):
    """How sure the agent is of the cause it found."""

    HIGH = "high"
    MEDIUM = "medium"
    LOW = "low"


InvestigationConfidenceLiteral: t.TypeAlias = t.Literal["high", "medium", "low"]
"""The values of :class:`InvestigationConfidence`, which arguments take as plain strings too."""
