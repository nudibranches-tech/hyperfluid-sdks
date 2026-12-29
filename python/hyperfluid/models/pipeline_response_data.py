# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class PipelineResponseData(BaseModel):
    """The `PipelineResponseData` object."""

    created_at: datetime

    harbor_id: UUID
    """The harbor the pipeline belongs to; the pipeline runs in that harbor's
    namespace."""

    id: UUID

    name: str

    org_id: UUID

    status: bool
    """`true` while the pipeline is scheduling runs — the inverse of
    `suspended`, kept as the field older clients read."""

    suspended: bool
    """Whether the underlying CronJob is suspended (no new scheduled runs)."""

    type: str

    schedule: str | None = None
    """Cron expression, `one_off` or `manual`: a manual pipeline has no
    schedule to suspend."""
