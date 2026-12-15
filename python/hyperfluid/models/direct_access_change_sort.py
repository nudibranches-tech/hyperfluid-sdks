# this file is @generated
import typing as t

from ..serialization import StrEnum


class DirectAccessChangeSort(StrEnum):
    """Sortable columns of the changes of access made outside a request. No `sort`
    keeps the default order, newest first."""

    CREATED_AT = "created_at"
    SCOPE_PATH = "scope_path"
    ACKNOWLEDGED = "acknowledged"


DirectAccessChangeSortLiteral: t.TypeAlias = t.Literal[
    "created_at", "scope_path", "acknowledged"
]
"""The values of :class:`DirectAccessChangeSort`, which arguments take as plain strings too."""
