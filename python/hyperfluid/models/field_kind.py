# this file is @generated
import typing as t

from ..serialization import StrEnum


class FieldKind(StrEnum):
    """The values of `FieldKind`; others are kept as received."""

    STRING = "string"
    TEXT = "text"
    INTEGER = "integer"
    NUMBER = "number"
    BOOLEAN = "boolean"
    DATE = "date"
    DATETIME = "datetime"
    ENUM = "enum"
    REF = "ref"


FieldKindLiteral: t.TypeAlias = t.Literal[
    "string", "text", "integer", "number", "boolean", "date", "datetime", "enum", "ref"
]
"""The values of :class:`FieldKind`, which arguments take as plain strings too."""
