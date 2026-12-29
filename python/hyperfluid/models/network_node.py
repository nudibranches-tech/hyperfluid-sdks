# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .network_node_kind import NetworkNodeKind
    from .platform_role import PlatformRole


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
    """External peers: the IP, the CIDR the network policy matched it to, and the DNS name it was
    seen resolving to."""

    cidr: str | None = None

    component: str | None = None
    """Platform nodes only: a stable key of the component (`metrics_scraper`,
    `kubelet`…), for translation. Unknown values are possible in later
    releases: fall back to `display_name`."""

    display_name: str | None = None
    """Platform nodes only: an English human name ("Metrics scraper"), for
    clients without i18n."""

    exposed: bool | None = None
    """Resource nodes only: the resource has an internet-facing endpoint."""

    fqdn: str | None = None

    harbor_id: UUID | None = None

    identity: str | None = None
    """Platform nodes only: the raw identity as the lens subtitle shows it:
    `reserved:host`, `<namespace>/<workload>`, `<namespace>/<Kind>/<name>`."""

    replicas: int | None = None
    """Platform nodes only: the distinct raw pod identities folded into this
    node; absent when there is one. Counts pods seen in the window, not live
    replicas, and only rows stored under a pod name (before the write-time
    normalisation): a row stored under its workload counts no pod."""

    resource_id: UUID | None = None
    """The console id of the resource, for its detail page. Absent for a kind
    the console has no detail page for."""

    resource_kind: str | None = None
    """The resource's kind, as the service links name it (`ContainerApp`,
    `ManagedPostgreSQL`, `HfVirtualMachine`…)."""

    resource_name: str | None = None

    role: PlatformRole | None = None
