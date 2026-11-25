# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .declared_by import DeclaredBy
    from .edge_cut import EdgeCut
    from .network_direction import NetworkDirection
    from .network_protocol import NetworkProtocol
    from .network_verdict import NetworkVerdict


@dataclasses.dataclass(kw_only=True)
class NetworkEdge(BaseModel):
    """The `NetworkEdge` object."""

    cuttable: bool
    """The edge can be cut: a declaration allows it and nothing cuts it yet.
    Whether the caller may do it is decided when they try."""

    destination: str
    """A [`NetworkNode::id`]."""

    direction: NetworkDirection

    first_seen: datetime

    flow_count: int
    """Flow events folded into this edge since it was first seen."""

    id: UUID

    last_seen: datetime

    protocol: NetworkProtocol

    source: str
    """A [`NetworkNode::id`]."""

    verdict: NetworkVerdict

    cut: EdgeCut | None = None

    declared_by: DeclaredBy | None = None

    entry_point: str | None = None
    """For traffic entering a resource that has a public endpoint: the
    hostname or address it is reached at from outside."""

    port: int | None = None
    """The destination port; `None` for ICMP."""
