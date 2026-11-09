# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class UpdatePipelineRequest(BaseModel):
    """Request body for PATCH /organizations/{org_id}/pipelines/{pipeline_id}"""

    suspend: bool
    """When true the underlying CronJob is suspended (no new runs will be scheduled)."""

    max_duration_minutes: int | None | Unset = UNSET
    """Wall-clock budget for one run, in minutes (1..=1440), or `null` to hand
    the budget back to the schedule — three times its interval, clamped into
    15 minutes ..= 6 hours.

    Applied as stated rather than as a patch, like `suspend` beside it: this
    is the value the pipeline should end up with. An omitted field therefore
    means "automatic", which is what every pipeline had before the column
    existed, so a caller written against the older shape is unaffected."""


class _UpdatePipelineRequestParamRequired(t.TypedDict):
    suspend: bool
    """When true the underlying CronJob is suspended (no new runs will be scheduled)."""


class UpdatePipelineRequestParam(_UpdatePipelineRequestParamRequired, total=False):
    """The JSON of :class:`UpdatePipelineRequest` as a dict, keyed by its JSON names: methods take either."""

    max_duration_minutes: int | None
    """Wall-clock budget for one run, in minutes (1..=1440), or `null` to hand
    the budget back to the schedule — three times its interval, clamped into
    15 minutes ..= 6 hours.

    Applied as stated rather than as a patch, like `suspend` beside it: this
    is the value the pipeline should end up with. An omitted field therefore
    means "automatic", which is what every pipeline had before the column
    existed, so a caller written against the older shape is unaffected."""
