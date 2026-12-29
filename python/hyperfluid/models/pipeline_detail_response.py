# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .off_peak_mode import OffPeakMode
    from .pipeline_detail_group import PipelineDetailGroup
    from .workload_egress import WorkloadEgress
    from .workload_egress_status import WorkloadEgressStatus


@dataclasses.dataclass(kw_only=True)
class PipelineDetailResponse(BaseModel):
    """The `PipelineDetailResponse` object."""

    created_at: datetime

    groups: list[PipelineDetailGroup]

    harbor_id: UUID
    """The harbor the pipeline belongs to; the pipeline runs in that harbor's
    namespace."""

    id: UUID

    name: str

    schedule: str
    """Cron expression for scheduled pipelines, or "one_off" for one-time runs."""

    status: bool

    suspended: bool

    type: str

    destination_prefix: str | None = None
    """The destination prefix applied to all files written to the destination bucket.
    Used to construct the correct S3 browser path from a source-relative ref key."""

    egress: WorkloadEgress | None = None

    egress_status: WorkloadEgressStatus | None = None

    off_peak: OffPeakMode | None = None
