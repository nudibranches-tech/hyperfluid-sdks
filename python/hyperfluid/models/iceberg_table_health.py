# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .table_health_finding import TableHealthFinding
    from .table_health_severity import TableHealthSeverity


@dataclasses.dataclass(kw_only=True)
class IcebergTableHealth(BaseModel):
    """One table, measured and graded.

    The raw measurement travels with the verdict on purpose: a badge nobody can
    check is a badge nobody believes, and the numbers are what make "compact
    this" an argument rather than an instruction."""

    findings: list[TableHealthFinding]

    in_maintenance_scope: bool
    """Whether the catalog's maintenance schedule would touch this table.

    A fragmented table its own schedule excludes is the finding nobody goes
    looking for: the maintenance page says everything succeeded, because
    everything it was allowed to touch did."""

    measured_at: datetime

    measured_by: str
    """`scan` (an on-demand sweep) or `run` (a maintenance run reporting the
    state it left the table in)."""

    partial_measurement: bool
    """True when only the basic `$files` aggregate could be read, so
    file-content-dependent findings could not be evaluated at all. The
    severity then covers less than it appears to, and the UI says so."""

    schema_name: str

    severity: TableHealthSeverity

    short_name: str
    """Bare table name, split out so the UI does not have to parse the FQN."""

    table_name: str
    """`catalog.schema.table` — the same string a maintenance run reports."""

    avg_data_file_bytes: int | None = None
    """Mean data file size — the number the compaction target is set against."""

    compacted_file_estimate: int | None = None
    """Roughly how few data files compaction could leave behind. A floor, not
    a promise: Iceberg will not merge across partitions."""

    data_bytes: int | None = None

    data_file_count: int | None = None

    delete_bytes: int | None = None

    delete_file_count: int | None = None

    file_count: int | None = None

    last_commit_at: datetime | None = None

    max_data_file_bytes: int | None = None

    min_data_file_bytes: int | None = None

    oldest_snapshot_at: datetime | None = None

    record_count: int | None = None

    small_data_file_count: int | None = None

    small_file_ratio: float | None = None
    """Share of data files below the threshold, `0..1`."""

    small_file_threshold_bytes: int | None = None
    """The threshold this measurement's small-file count was taken against.
    Shown so a reader can tell a stale grading from a current one."""

    snapshot_count: int | None = None

    total_bytes: int | None = None
