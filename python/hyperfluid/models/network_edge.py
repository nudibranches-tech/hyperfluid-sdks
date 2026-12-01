# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .declared_by import DeclaredBy
    from .edge_class import EdgeClass
    from .edge_cut import EdgeCut
    from .edge_link import EdgeLink
    from .network_direction import NetworkDirection
    from .network_protocol import NetworkProtocol
    from .network_verdict import NetworkVerdict


@dataclasses.dataclass(kw_only=True)
class NetworkEdge(BaseModel):
    """The `NetworkEdge` object."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "class_": "class",
    }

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

    avg_flows_per_sec: float | None = None
    """`flow_count` over the edge's life, in seconds (at least 60). Hubble flow
    events, not connections: the weight of a line, never a rate "now"."""

    class_: EdgeClass | None = None

    cut: EdgeCut | None = None

    declared_by: DeclaredBy | None = None

    entry_point: str | None = None
    """For traffic entering a resource that has a public endpoint: the
    hostname or address it is reached at from outside."""

    idle: bool | None = None
    """Observed, and last seen more than 15 minutes before the collector's last
    success. `false` when the collector has no success yet: a stale
    collector never turns lines idle. A missing value means `false`."""

    link: EdgeLink | None = None

    observed: bool | None = None
    """`false`: a declared link no observed edge matches (only with
    `include_declared`). A missing value means `true`."""

    platform_expected: bool | None = None
    """`class == platform` only: whether the platform component's role explains
    this flow. `None` for the other classes."""

    port: int | None = None
    """The destination port; `None` for ICMP."""
