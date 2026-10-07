# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .egress_flow_summary_dto import EgressFlowSummaryDto


@dataclasses.dataclass(kw_only=True)
class GithubRunnerPoolEgressFlowsResponse(BaseModel):
    """Aggregated egress flows for one CI Farm runner pool, forwarded and blocked.

    Scoped to the pool the same way the logs are — by the
    `hyperfluid.io/github-runner` pod label — because runner pods are ephemeral
    (ARC replaces them after every job) and every pool of a harbor shares one
    namespace, so neither the pod name nor the namespace identifies a pool.

    Best-effort by construction: Hubble Relay keeps a bounded in-memory ring
    buffer, so this answers "what happened in the last few minutes", never "what
    has this pool ever dialled". That is the right shape for the job it does —
    a user reads it right after a workflow step failed, and the destination they
    need is the one that was just blocked."""

    flows: list[EgressFlowSummaryDto]

    resource_id: str
    """`"{harbor_id}/{pool_name}"` — see [`pool_resource_id`]."""

    resource_type: str

    window_secs: int
    """Effective lookback window this response covers, in seconds."""
