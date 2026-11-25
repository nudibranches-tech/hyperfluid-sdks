# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class NetworkEdgeAuditLog(BaseModel):
    """Audit payload for an edge of the network map that was cut or restored
    (#5723), by an organization member from the console or a platform
    administrator from the cockpit."""

    actor: str
    """The principal: `user:<uuid>`, `service_account:<uuid>` or
    `platform_admin:<subject>`."""

    declaration_kind: str
    """The declaration the cut was written to: `service_link`,
    `public_ingress` or `internet_egress`."""

    declaration_name: str
    """The object that carries it: the service link, or the `ContainerApp`."""

    destination: str

    edge_id: UUID
    """The stored edge the caller acted on."""

    harbor: str

    harbor_id: UUID

    owner: str
    """`organization` or `platform`: whose lock the cut is."""

    protocol: str

    reason: str
    """Why, as the caller wrote it."""

    resource_id: str
    """`<harbor_slug>/<declaring object name>`, named `resource_id` so the
    audit-log API's `event->'data'->>'resource_id'` filter reaches this event."""

    source: str
    """The edge's peers, as the map keys them."""

    port: int | None = None
    """The destination port, `None` for a protocol without one."""
