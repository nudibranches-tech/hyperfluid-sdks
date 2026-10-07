# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .pipeline_response_data import PipelineResponseData
    from .pipeline_type_count import PipelineTypeCount


@dataclasses.dataclass(kw_only=True)
class PipelinesStats(BaseModel):
    """Response for `GET /organizations/{organization_id}/pipelines/stats` — every
    number the pipelines overview page needs, aggregated in SQL rather than
    derived client-side from a fetched page of rows (which silently undercounts
    past the list endpoint's page-size ceiling)."""

    active: int
    """Pipelines currently scheduling runs (`suspended = false`)."""

    by_type: list[PipelineTypeCount]
    """Per-type counts, most common type first."""

    recent: list[PipelineResponseData]
    """The most recently created pipelines, newest first. Capped at 6 to match
    `RECENT_LIMIT` in the console's `pipelines/overview.tsx`."""

    suspended: int
    """Pipelines with no new scheduled runs (`suspended = true`)."""

    total: int
    """Total pipelines matching the request's scope, across every type and
    suspend state."""
