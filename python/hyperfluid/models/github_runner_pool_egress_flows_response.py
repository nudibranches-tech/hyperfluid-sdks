# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .egress_flow_summary_dto import EgressFlowSummaryDto


@dataclasses.dataclass(kw_only=True)
class GithubRunnerPoolEgressFlowsResponse(BaseModel):
    """Aggregated egress flows for one CI Farm runner pool, forwarded and blocked."""

    flows: list[EgressFlowSummaryDto]

    resource_id: str
    """`"{harbor_id}/{pool_name}"`."""

    resource_type: str

    window_secs: int
    """Effective lookback window this response covers, in seconds."""
