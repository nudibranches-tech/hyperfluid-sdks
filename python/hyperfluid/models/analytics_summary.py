# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AnalyticsSummary(BaseModel):
    """The `AnalyticsSummary` object."""

    failed_queries: int

    success_rate: float

    successful_queries: int

    total_queries: int

    avg_execution_time_ms: float | None = None

    avg_peak_memory_bytes: float | None = None

    p95_execution_time_ms: float | None = None

    total_bytes_scanned: int | None = None
