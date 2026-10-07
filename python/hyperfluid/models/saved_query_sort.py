# this file is @generated
import typing as t

from ..serialization import StrEnum


class SavedQuerySort(StrEnum):
    """Sortable columns of the saved-queries list. A closed vocabulary rather
    than a free-text column name: the repository maps each variant to a fixed
    `ORDER BY` fragment, so caller input never reaches the SQL string."""

    NEXT_RUN = "next_run"
    LAST_RUN = "last_run"
    TITLE = "title"
    FAILURES = "failures"
    UPDATED_AT = "updated_at"


SavedQuerySortLiteral: t.TypeAlias = t.Literal[
    "next_run", "last_run", "title", "failures", "updated_at"
]
"""The values of :class:`SavedQuerySort`, which arguments take as plain strings too."""
