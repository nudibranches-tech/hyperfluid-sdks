# this file is @generated
import typing as t

from ..serialization import StrEnum


class TriggerAt(StrEnum):
    """When a manual run of a pipeline starts (ADR-0084 D17)."""

    NOW = "now"
    OFFPEAK = "offpeak"


TriggerAtLiteral: t.TypeAlias = t.Literal["now", "offpeak"]
"""The values of :class:`TriggerAt`, which arguments take as plain strings too."""
