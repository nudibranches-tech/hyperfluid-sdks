# this file is @generated
import typing as t

from ..serialization import StrEnum


class ManagedPostgresqlImportSort(StrEnum):
    """Sortable columns of an instance's import history. A closed vocabulary:
    the repository maps each variant to a fixed `ORDER BY` fragment, so caller
    input never reaches the SQL. No `sort` keeps the default, newest import
    first (`created_at` descending)."""

    FILE_NAME = "file_name"
    FORMAT = "format"
    DB_USERNAME = "db_username"
    PHASE = "phase"
    STARTED_AT = "started_at"
    DURATION = "duration"


ManagedPostgresqlImportSortLiteral: t.TypeAlias = t.Literal[
    "file_name", "format", "db_username", "phase", "started_at", "duration"
]
"""The values of :class:`ManagedPostgresqlImportSort`, which arguments take as plain strings too."""
