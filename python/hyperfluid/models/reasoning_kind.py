# this file is @generated
import typing as t

from ..serialization import StrEnum


class ReasoningKind(StrEnum):
    """How a model's effort choices are best presented: a ladder of `levels`, or an
    on/off `toggle` (every effort maps to a boolean at the reasoning key)."""

    LEVELS = "levels"
    TOGGLE = "toggle"


ReasoningKindLiteral: t.TypeAlias = t.Literal["levels", "toggle"]
"""The values of :class:`ReasoningKind`, which arguments take as plain strings too."""
