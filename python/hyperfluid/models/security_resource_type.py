# this file is @generated
import typing as t

from ..serialization import StrEnum


class SecurityResourceType(StrEnum):
    """Type of resource being accessed."""

    CATALOG = "catalog"
    SCHEMA = "schema"
    TABLE = "table"
    COLUMN = "column"


SecurityResourceTypeLiteral: t.TypeAlias = t.Literal[
    "catalog", "schema", "table", "column"
]
"""The values of :class:`SecurityResourceType`, which arguments take as plain strings too."""
