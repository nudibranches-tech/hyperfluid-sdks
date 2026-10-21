# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class UpsertOptimizeConfigRequest(BaseModel):
    """The `UpsertOptimizeConfigRequest` object."""

    analyze_statistics_enabled: bool | None = None
    """Collect table statistics with `ANALYZE` on every run. Off by default."""

    compact_files_enabled: bool | None = None

    compact_files_size_threshold: str | None | Unset = UNSET

    exclude_patterns: list[str] | None = None

    expire_snapshots_enabled: bool | None = None

    expire_snapshots_retention: str | None | Unset = UNSET

    include_patterns: list[str] | None = None

    max_duration_minutes: int | None | Unset = UNSET

    max_parallel_tables: int | None = None

    remove_orphan_files_enabled: bool | None = None

    remove_orphan_files_retention: str | None | Unset = UNSET

    schedule: str | None = None

    skip_unchanged: bool | None = None

    suspend: bool | None = None
