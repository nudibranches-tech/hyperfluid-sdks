# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class PipelineStats(BaseModel):
    """Aggregated statistics for a pipeline, derived from its run history."""

    completed_runs: int

    failed_runs: int

    total_failures: int

    total_runs: int

    last_run_at: str | None = None
