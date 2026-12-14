# this file is @generated
import typing as t

from ..serialization import StrEnum


class SecretSort(StrEnum):
    """Sortable columns of the secrets list. A closed vocabulary: the repository
    maps each variant to a fixed `ORDER BY` fragment, so caller input never
    reaches the SQL. No `sort` keeps the default order, by name."""

    NAME = "name"
    SECRET_TYPE = "secret_type"
    CREATED_BY = "created_by"
    CREATED_AT = "created_at"


SecretSortLiteral: t.TypeAlias = t.Literal[
    "name", "secret_type", "created_by", "created_at"
]
"""The values of :class:`SecretSort`, which arguments take as plain strings too."""
