# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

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

    schedule: str | None = None

    skip_unchanged: bool | None = None

    suspend: bool | None = None


class UpsertOptimizeConfigRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`UpsertOptimizeConfigRequest` as a dict, keyed by its JSON names: methods take either."""

    analyze_statistics_enabled: bool
    """Collect table statistics with `ANALYZE` on every run. Off by default."""

    compact_files_enabled: bool

    compact_files_size_threshold: str | None

    exclude_patterns: list[str]

    expire_snapshots_enabled: bool

    expire_snapshots_retention: str | None

    include_patterns: list[str]

    max_duration_minutes: int | None

    max_parallel_tables: int

    remove_orphan_files_enabled: bool

    schedule: str

    skip_unchanged: bool

    suspend: bool
