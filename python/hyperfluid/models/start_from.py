# this file is @generated
import typing as t

from ..serialization import StrEnum


class StartFrom(StrEnum):
    """The values of `StartFrom`; others are kept as received."""

    CURRENT = "current"
    ASSIST = "assist"


StartFromLiteral: t.TypeAlias = t.Literal["current", "assist"]
"""The values of :class:`StartFrom`, which arguments take as plain strings too."""
