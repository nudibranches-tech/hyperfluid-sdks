# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .workload_egress import WorkloadEgress, WorkloadEgressParam


@dataclasses.dataclass(kw_only=True)
class SetPipelineEgressRequest(BaseModel):
    """Request body for PUT /organizations/{org_id}/pipelines/{pipeline_id}/egress."""

    egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET


class SetPipelineEgressRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`SetPipelineEgressRequest` as a dict, keyed by its JSON names: methods take either."""

    egress: WorkloadEgress | WorkloadEgressParam | None
