# this file is @generated
import typing as t

from ..serialization import StrEnum


class SpreadLevel(StrEnum):
    """How strict spread is on this platform (D12). One setting for the whole
    platform (chart `placement.spread`); the wire form is the variant name."""

    BEST_EFFORT = "BestEffort"
    REQUIRED = "Required"


SpreadLevelLiteral: t.TypeAlias = t.Literal["BestEffort", "Required"]
"""The values of :class:`SpreadLevel`, which arguments take as plain strings too."""
