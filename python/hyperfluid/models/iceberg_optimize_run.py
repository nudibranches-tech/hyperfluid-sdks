# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class IcebergOptimizeRun(BaseModel):
    """The `IcebergOptimizeRun` object."""

    created_at: datetime

    id: UUID

    optimize_config_id: UUID

    started_at: datetime

    status: str

    trigger_source: str
    """`scheduled` or `manual`."""

    completed_at: datetime | None = None

    duration_ms: int | None = None
    """Wall-clock duration measured by the runner."""

    error_details: t.Any = None
    """Errors the runner reported. Always `null` in the history list; read the
    run itself (`GET …/optimize/runs/{run_id}`) for it."""

    finished_reason: str | None = None
    """Set when the terminal status did not come from the runner itself (today:
    the stuck-run reaper)."""

    job_name: str | None = None

    log_output: str | None = None
    """Raw log lines the runner reported, newest last. The pod's full output
    lives in the log store and is read through the run's `/logs` route;
    this is the summary the runner chose to persist. Always `null` in the
    history list; read the run itself for it."""

    metrics: t.Any = None
    """Run-level outcome totals — see [`OptimizeRunMetrics`]."""

    namespace: str | None = None

    pod_name: str | None = None
    """Pod that executed the run, as it reported itself. Scopes the log query;
    `None` means the run never got far enough to register."""

    table_results: t.Any = None
    """Per-table results — see [`OptimizeTableResult`]. Always `null` in the
    history list; read the run itself for it."""

    tables_failed: int | None = None

    tables_processed: int | None = None

    tables_succeeded: int | None = None
