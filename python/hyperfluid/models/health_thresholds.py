# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class HealthThresholds(BaseModel):
    """What "too small", "too many deletes" and "too much history" currently mean
    for this catalog."""

    from_schedule: bool
    """True when these came from the catalog's own maintenance schedule rather
    than from the defaults."""

    small_file_threshold_bytes: int
    """Derived from the schedule's `compact_files.file_size_threshold`, or the
    platform default when no schedule exists."""

    snapshot_retention_days: float
    """Derived from `expire_snapshots.retention_threshold`, in days."""
