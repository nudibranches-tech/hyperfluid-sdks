# this file is @generated
import typing as t

from ..serialization import StrEnum


class LifecycleRuleStatusInput(StrEnum):
    """Whether a lifecycle rule runs."""

    ENABLED = "enabled"
    DISABLED = "disabled"


LifecycleRuleStatusInputLiteral: t.TypeAlias = t.Literal["enabled", "disabled"]
"""The values of :class:`LifecycleRuleStatusInput`, which arguments take as plain strings too."""
