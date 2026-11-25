# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .network_node_kind import NetworkNodeKind


@dataclasses.dataclass(kw_only=True)
class NetworkNode(BaseModel):
    """The `NetworkNode` object."""

    anonymous: bool
    """A peer of another organization, or one the caller may not see, drawn
    without identity."""

    id: str
    """Stable within the response; the `source` and `destination` of the edges."""

    kind: NetworkNodeKind

    label: str
    """What to draw: the resource's name, the address (or DNS name) of an
    external peer, the component's name."""

    address: str | None = None
    """External peers: the IP, the CIDR Cilium matched it to, and the DNS name
    it was seen resolving to."""

    cidr: str | None = None

    fqdn: str | None = None

    harbor_id: UUID | None = None

    resource_id: UUID | None = None
    """The console id of the resource, for its detail page. `None` for a kind
    the console has no detail page for."""

    resource_kind: str | None = None
    """The resource's kind, as the service links name it (`ContainerApp`,
    `ManagedPostgreSQL`, `HfVirtualMachine`…)."""

    resource_name: str | None = None
