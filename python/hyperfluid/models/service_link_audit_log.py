# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .service_link_audit_endpoint import ServiceLinkAuditEndpoint


@dataclasses.dataclass(kw_only=True)
class ServiceLinkAuditLog(BaseModel):
    """Audit payload for a service link created or deleted through the console.
    The actor is the enclosing request's `oauth_id`; `actor_kind` says whether
    that is a `user` or a `service_account`."""

    actor_kind: str
    """`user` or `service_account`."""

    consumer: ServiceLinkAuditEndpoint

    harbor: str

    harbor_id: UUID

    link: str
    """The ServiceLink object name."""

    ports: list[str]
    """The ports the link names, as the creator asked for them: port names
    (`ssh`) for a virtual machine target, `<port>/<protocol>` pairs
    otherwise. Empty when the operator resolves the default."""

    resource_id: str
    """`<harbor_slug>/<link_name>`, named `resource_id` so the audit-log API's
    `event->'data'->>'resource_id'` filter reaches this event."""

    target: ServiceLinkAuditEndpoint

    resolved_ports: list[str] | None = None
    """What those ports resolved to when the event was recorded, as
    `<port>/<protocol>`: against the target's declaration at create, and the
    ports the link had opened at delete. A name can later be rebound to
    another number, so `ports` alone does not say which port was opened."""
