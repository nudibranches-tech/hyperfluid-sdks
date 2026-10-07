# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .gpu_fleet_summary import GpuFleetSummary
    from .gpu_node_view import GpuNodeView


@dataclasses.dataclass(kw_only=True)
class GpuResourcesResponse(BaseModel):
    """Cluster GPU inventory + allocation for the AI Gateway Resources tab."""

    nodes: list[GpuNodeView]
    """Per-node inventory + allocation, one entry per `GpuNode` CR."""

    summary: GpuFleetSummary
