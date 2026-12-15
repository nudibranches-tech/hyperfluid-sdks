# this file is @generated
import typing as t

from ..serialization import StrEnum


class ManagedPostgresqlBackupSort(StrEnum):
    """Sortable columns of an instance's backup list. A closed vocabulary: the
    repository maps each variant to a fixed `ORDER BY` fragment, so caller
    input never reaches the SQL. No `sort` keeps the default, newest backup
    first (`created_at` descending)."""

    NAME = "name"
    PHASE = "phase"
    STARTED_AT = "started_at"
    DURATION = "duration"
    SIZE_BYTES = "size_bytes"


ManagedPostgresqlBackupSortLiteral: t.TypeAlias = t.Literal[
    "name", "phase", "started_at", "duration", "size_bytes"
]
"""The values of :class:`ManagedPostgresqlBackupSort`, which arguments take as plain strings too."""
