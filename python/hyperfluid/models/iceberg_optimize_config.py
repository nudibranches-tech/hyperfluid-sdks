# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class IcebergOptimizeConfig(BaseModel):
    """The `IcebergOptimizeConfig` object."""

    analyze_statistics_enabled: bool

    compact_files_enabled: bool

    created_at: datetime

    data_container_id: UUID

    exclude_patterns: list[str]
    """Glob patterns excluded after `include_patterns` has been applied."""

    expire_snapshots_enabled: bool

    id: UUID

    include_patterns: list[str]
    """Glob patterns matched against `schema.table`. Empty means every table."""

    max_parallel_tables: int
    """How many tables the runner may optimize concurrently."""

    remove_orphan_files_enabled: bool

    schedule: str

    skip_unchanged: bool
    """Skip a table whose current snapshot is the one a previous run already
    left it optimized at."""

    suspend: bool

    updated_at: datetime

    compact_files_size_threshold: str | None = None

    expire_snapshots_retention: str | None = None

    last_run_at: datetime | None = None

    last_run_status: str | None = None

    max_duration_minutes: int | None = None
    """Wall-clock budget for a run. `None` means unbounded, which is also what
    every pre-existing config has."""

    remove_orphan_files_retention: str | None = None

    tables_optimized: int | None = None
