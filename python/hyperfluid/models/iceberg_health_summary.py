# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .iceberg_health_scan import IcebergHealthScan


@dataclasses.dataclass(kw_only=True)
class IcebergHealthSummary(BaseModel):
    """The catalog at a glance."""

    delete_files_total: int

    reclaimable_files: int
    """Data files compaction could plausibly remove, summed over tables that
    need it."""

    small_files_total: int
    """Small data files across the catalog — the raw size of the compaction
    backlog."""

    tables_critical: int

    tables_healthy: int

    tables_measured: int

    tables_needing_attention_out_of_scope: int
    """Tables that need attention and that the maintenance schedule does not
    cover — work the nightly run will never do, however green it looks."""

    tables_unknown: int

    tables_warning: int

    last_scan: IcebergHealthScan | None = None

    newest_measured_at: datetime | None = None

    oldest_measured_at: datetime | None = None
    """Oldest measurement in the set: how far behind the whole picture is."""
