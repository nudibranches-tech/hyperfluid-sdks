# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class BifrostOverviewResponse(BaseModel):
    """The `BifrostOverviewResponse` object."""

    distinct_principals: int

    distinct_tables: int

    end: int

    error_rate: float

    range: str
    """The preset read (`1h`…), or `custom` for an explicit `from`/`to`."""

    start: int

    total_queries: int

    p50_duration_ms: float | None = None

    p95_duration_ms: float | None = None

    p99_duration_ms: float | None = None

    total_bytes: int | None = None
    """Absent under the same empty-window rule as `total_rows`; also honestly
    PARTIAL by construction — `bytes_scanned` is Trino-only, so a non-absent value still
    undercounts non-Trino consumption."""

    total_rows: int | None = None
    """Absent when the window has zero matching events."""
