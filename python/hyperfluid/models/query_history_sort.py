# this file is @generated
import typing as t

from ..serialization import StrEnum


class QueryHistorySort(StrEnum):
    """Sortable columns of the query history list (a scheduled query's runs, or a
    user's own history). A closed vocabulary: the repository maps each variant
    to a fixed `ORDER BY` fragment, so caller input never reaches the SQL."""

    CREATED_AT = "created_at"
    STATUS = "status"
    EXECUTION_TIME_MS = "execution_time_ms"
    ROWS_RETURNED = "rows_returned"


QueryHistorySortLiteral: t.TypeAlias = t.Literal[
    "created_at", "status", "execution_time_ms", "rows_returned"
]
"""The values of :class:`QueryHistorySort`, which arguments take as plain strings too."""
