# this file is @generated
import typing as t

from ..serialization import StrEnum


class DeltaOp(StrEnum):
    """The values of `DeltaOp`; others are kept as received."""

    ADD = "add"
    MODIFY = "modify"
    REMOVE = "remove"


DeltaOpLiteral: t.TypeAlias = t.Literal["add", "modify", "remove"]
"""The values of :class:`DeltaOp`, which arguments take as plain strings too."""
