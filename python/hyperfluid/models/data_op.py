# this file is @generated
import typing as t

from ..serialization import StrEnum


class DataOp(StrEnum):
    """The values of `DataOp`; others are kept as received."""

    ADD_ENTITY = "add_entity"
    ADD_FIELD = "add_field"
    REMOVE_FIELD = "remove_field"
    RETYPE_FIELD = "retype_field"


DataOpLiteral: t.TypeAlias = t.Literal[
    "add_entity", "add_field", "remove_field", "retype_field"
]
"""The values of :class:`DataOp`, which arguments take as plain strings too."""
