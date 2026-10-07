# this file is @generated
import typing as t

from ..serialization import StrEnum


class Comparator(StrEnum):
    """Which side of the threshold is the bad side."""

    GT = "gt"
    LT = "lt"


ComparatorLiteral: t.TypeAlias = t.Literal["gt", "lt"]
"""The values of :class:`Comparator`, which arguments take as plain strings too."""
