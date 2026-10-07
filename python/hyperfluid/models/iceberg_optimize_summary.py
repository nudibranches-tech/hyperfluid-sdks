# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class IcebergOptimizeSummary(BaseModel):
    """Rolling outcome of a catalog's maintenance, over the summary window.

    Everything here is derived from runs the console recorded, not from the
    metrics store: the runner is a batch pod that is gone by the time anyone
    looks, so its outcome numbers are reported to us and kept, rather than
    scraped."""

    bytes_reclaimed: int
    """Storage the window's runs handed back, i.e. sum of `bytes_before -
    bytes_after` over runs where both were measured. Can be negative:
    compaction rewrites files and a run can legitimately end up larger."""

    files_removed: int
    """Files merged away, same basis as `bytes_reclaimed`."""

    runs_failed: int

    runs_running: int
    """Runs still in flight (or never terminated) at read time."""

    runs_succeeded: int

    runs_total: int

    snapshots_expired: int

    window_days: int
    """Length of the window these totals cover."""

    avg_duration_ms: int | None = None
    """Median-free on purpose: the average is what a capacity conversation
    uses, and a single run's outlier is visible in the history right below."""

    last_run_at: datetime | None = None

    last_run_status: str | None = None

    last_success_at: datetime | None = None

    tables_last_run: int | None = None
