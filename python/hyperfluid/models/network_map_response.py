# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .collector_status import CollectorStatus
    from .network_edge import NetworkEdge
    from .network_node import NetworkNode


@dataclasses.dataclass(kw_only=True)
class NetworkMapResponse(BaseModel):
    """The `NetworkMapResponse` object."""

    collector: CollectorStatus

    edges: list[NetworkEdge]

    nodes: list[NetworkNode]

    since: datetime
    """Edges last seen at or after this instant."""

    truncated: bool
    """More edges matched than the response carries; narrow the filters."""
