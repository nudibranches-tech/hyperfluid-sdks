# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class IcebergHealthScan(BaseModel):
    """One sweep of a catalog."""

    data_container_id: UUID

    id: UUID

    started_at: datetime

    status: str
    """`running`, `Success`, `PartialFailure`, `Failed` or `Aborted`."""

    tables_failed: int

    tables_scanned: int

    completed_at: datetime | None = None

    error: str | None = None

    tables_total: int | None = None
    """`None` until the sweep has finished listing the catalog."""

    triggered_by: UUID | None = None
