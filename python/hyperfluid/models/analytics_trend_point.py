# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AnalyticsTrendPoint(BaseModel):
    """The `AnalyticsTrendPoint` object."""

    bucket: datetime

    failed_count: int

    query_count: int

    avg_execution_time_ms: float | None = None
