# this file is @generated
import typing as t

from ..serialization import StrEnum


class CheckState(StrEnum):
    """The values of `CheckState`; others are kept as received."""

    DESCRIBED = "described"
    CHECKED = "checked"
    FAILING = "failing"


CheckStateLiteral: t.TypeAlias = t.Literal["described", "checked", "failing"]
"""The values of :class:`CheckState`, which arguments take as plain strings too."""
