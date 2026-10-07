# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .metrics_range import MetricsRange


@dataclasses.dataclass(kw_only=True)
class BifrostOverviewResponse(BaseModel):
    """The `BifrostOverviewResponse` object."""

    distinct_principals: int

    distinct_tables: int

    end: int

    error_rate: float

    range: MetricsRange

    start: int

    total_queries: int

    p50_duration_ms: float | None = None

    p95_duration_ms: float | None = None

    p99_duration_ms: float | None = None

    total_bytes: int | None = None
    """`None` under the same empty-window rule as `total_rows`; also honestly
    PARTIAL by construction — `bytes_scanned` is Trino-only (ADR-0022:
    null on graphql/fts/vector paths), so a non-`None` value still
    undercounts non-Trino consumption."""

    total_rows: int | None = None
    """`None` when the window has zero matching events."""
