# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class GcStatusResponse(BaseModel):
    """GC schedule and last-run status for a harbor's registry."""

    schedule: str
    """Active cron schedule (5-field). Falls back to `"0 3 * * *"` when not
    set on the spec — matches the platform default."""

    suspended: bool
    """Whether the daily GC CronJob is suspended. `false` when not set on the spec."""

    last_gc_result: str | None = None
    """Result of the most-recent GC job: `"WaitingForBackup"`,
    `"WaitingForReadOnly"`, `"Running"`, `"Succeeded"`, or `"Failed"`. `null` until the first GC run is recorded."""

    last_gc_time: str | None = None
    """RFC3339 timestamp of the most-recent GC job's completion (or creation
    time if still running). `null` until the first GC run completes."""
