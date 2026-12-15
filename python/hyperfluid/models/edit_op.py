# this file is @generated
import typing as t

from ..serialization import StrEnum


class EditOp(StrEnum):
    """The values of `EditOp`; others are kept as received."""

    ADD = "add"
    MODIFY = "modify"
    REMOVE = "remove"


EditOpLiteral: t.TypeAlias = t.Literal["add", "modify", "remove"]
"""The values of :class:`EditOp`, which arguments take as plain strings too."""
