# this file is @generated
import typing as t

from ..serialization import StrEnum


class RunStepState(StrEnum):
    """The values of `RunStepState`; others are kept as received."""

    DONE = "done"
    ACTIVE = "active"
    TODO = "todo"


RunStepStateLiteral: t.TypeAlias = t.Literal["done", "active", "todo"]
"""The values of :class:`RunStepState`, which arguments take as plain strings too."""
