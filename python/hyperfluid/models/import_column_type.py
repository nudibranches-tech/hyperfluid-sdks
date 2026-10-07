# this file is @generated
import typing as t

from ..serialization import StrEnum


class ImportColumnType(StrEnum):
    """The Trino type a column is created with."""

    VARCHAR = "varchar"
    BIGINT = "bigint"
    DOUBLE = "double"
    BOOLEAN = "boolean"
    DATE = "date"
    TIMESTAMP = "timestamp"


ImportColumnTypeLiteral: t.TypeAlias = t.Literal[
    "varchar", "bigint", "double", "boolean", "date", "timestamp"
]
"""The values of :class:`ImportColumnType`, which arguments take as plain strings too."""
