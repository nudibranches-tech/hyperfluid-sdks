# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .optimize_operation_result import OptimizeOperationResult


@dataclasses.dataclass(kw_only=True)
class OptimizeTableResult(BaseModel):
    """What one table looked like before and after its operations ran.

    Trino's `ALTER TABLE … EXECUTE optimize` reports nothing about what it did,
    so these are measured by the runner from the table's own `$files` and
    `$snapshots` metadata tables on either side of the operations. `None` means
    the measurement itself failed — never zero, which would read as "nothing to
    reclaim"."""

    operations: list[OptimizeOperationResult]

    status: str
    """`pending` (in scope, not started), `running` (in flight), `ok`, `failed`
    or `skipped`."""

    table: str

    bytes_after: int | None | Unset = UNSET

    bytes_before: int | None | Unset = UNSET

    duration_ms: int | None | Unset = UNSET

    files_after: int | None | Unset = UNSET

    files_before: int | None | Unset = UNSET

    layout: dict[str, t.Any] | None | Unset = UNSET
    """The table's full physical layout as the run LEFT it, which is what the
    health store is graded on. Absent for a skipped table (nothing was
    measured) and for a report from a runner that predates the field, so an
    older image degrades to "health is not refreshed by runs" rather than to
    a wall of blank measurements.

    Opaque in the OpenAPI on purpose: it is transport from the runner into
    the health store, and nothing in the console reads it off a run. The
    typed shape the UI does read is `IcebergTableHealth`, from the health
    routes."""

    skip_reason: str | None | Unset = UNSET
    """Why the table was skipped (unchanged since last run, out of time budget,
    excluded by pattern)."""

    snapshot_id: str | None | Unset = UNSET
    """Snapshot id current at the end of the table's run — the value the next
    run compares against when `skip_unchanged` is on."""

    snapshots_after: int | None | Unset = UNSET

    snapshots_before: int | None | Unset = UNSET
