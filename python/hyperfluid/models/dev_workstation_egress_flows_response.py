# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .egress_flow_summary_dto import EgressFlowSummaryDto


@dataclasses.dataclass(kw_only=True)
class DevWorkstationEgressFlowsResponse(BaseModel):
    """Aggregated egress flows for a workstation pod. Best-effort: Hubble
    Relay's ring buffer, not a complete historical record — see the module doc."""

    flows: list[EgressFlowSummaryDto]

    window_secs: int
    """Effective lookback window this response covers, in seconds."""
