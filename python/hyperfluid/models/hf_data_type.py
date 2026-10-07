# this file is @generated
import typing as t

from ..serialization import StrEnum


class HfDataType(StrEnum):
    """The values of `HfDataType`; others are kept as received."""

    INT = "Int"
    STRING = "String"
    FLOAT = "Float"
    DOUBLE = "Double"
    BOOLEAN = "Boolean"
    DATE = "Date"
    TIMESTAMP = "Timestamp"
    STRING_ARRAY = "StringArray"


HfDataTypeLiteral: t.TypeAlias = t.Literal[
    "Int", "String", "Float", "Double", "Boolean", "Date", "Timestamp", "StringArray"
]
"""The values of :class:`HfDataType`, which arguments take as plain strings too."""
