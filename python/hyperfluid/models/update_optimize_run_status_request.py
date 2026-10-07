# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .optimize_run_metrics import OptimizeRunMetrics
    from .optimize_table_result import OptimizeTableResult


@dataclasses.dataclass(kw_only=True)
class UpdateOptimizeRunStatusRequest(BaseModel):
    """The `UpdateOptimizeRunStatusRequest` object."""

    status: str

    duration_ms: int | None | Unset = UNSET

    errors: list[t.Any] | None | Unset = UNSET

    logs: list[str] | None | Unset = UNSET

    metrics: OptimizeRunMetrics | None | Unset = UNSET

    table_results: list[OptimizeTableResult] | None | Unset = UNSET

    tables_failed: int | None | Unset = UNSET

    tables_processed: int | None | Unset = UNSET

    tables_succeeded: int | None | Unset = UNSET
