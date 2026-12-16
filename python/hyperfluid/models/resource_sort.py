# this file is @generated
import typing as t

from ..serialization import StrEnum


class ResourceSort(StrEnum):
    """The column the resource list can be ordered by. The repository maps each
    variant to a fixed `ORDER BY` fragment, so caller input never reaches the
    SQL. No `sort` keeps the default: name, case-insensitively, then kind and id."""

    NAME = "name"
    KIND = "kind"
    STATUS = "status"
    CREATED_AT = "created_at"
    UPDATED_AT = "updated_at"


ResourceSortLiteral: t.TypeAlias = t.Literal[
    "name", "kind", "status", "created_at", "updated_at"
]
"""The values of :class:`ResourceSort`, which arguments take as plain strings too."""
