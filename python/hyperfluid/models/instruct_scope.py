# this file is @generated
import typing as t

from ..serialization import StrEnum


class InstructScope(StrEnum):
    """The values of `InstructScope`; others are kept as received."""

    ADD_HERE = "add_here"
    NEW_CHANGE = "new_change"


InstructScopeLiteral: t.TypeAlias = t.Literal["add_here", "new_change"]
"""The values of :class:`InstructScope`, which arguments take as plain strings too."""
