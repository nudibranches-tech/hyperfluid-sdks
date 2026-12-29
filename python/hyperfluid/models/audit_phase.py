# this file is @generated
import typing as t

from ..serialization import StrEnum


class AuditPhase(StrEnum):
    """Which moment of a call a record describes."""

    INTENT = "intent"
    OUTCOME = "outcome"
    REFUSAL = "refusal"


AuditPhaseLiteral: t.TypeAlias = t.Literal["intent", "outcome", "refusal"]
"""The values of :class:`AuditPhase`, which arguments take as plain strings too."""
