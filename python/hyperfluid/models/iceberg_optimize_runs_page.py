# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .iceberg_optimize_run import IcebergOptimizeRun


@dataclasses.dataclass(kw_only=True)
class IcebergOptimizeRunsPage(BaseModel):
    """One page of `GET /data-containers/{data_container_id}/optimize/history`.

    Same pagination contract as `PipelinesPage` (`data`/`total`/`page`/`limit`)."""

    data: list[IcebergOptimizeRun]
    """Newest first. Each run comes without its heavy fields (`error_details`,
    `log_output` and `table_results` are `null`); the run's own route
    returns them."""

    limit: int
    """Page size actually served."""

    page: int
    """Zero-based page index actually served."""

    total: int
    """Every run of this catalog, ignoring `page`/`limit`."""
