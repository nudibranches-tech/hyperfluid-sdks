# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .port_forward_end_reason import PortForwardEndReason
    from .port_forward_phase import PortForwardPhase
    from .port_forward_principal_kind import PortForwardPrincipalKind


@dataclasses.dataclass(kw_only=True)
class PortForwardLog(BaseModel):
    """Audit payload for one row of a port-forward session (ADR-0062). The actor
    is the enclosing request's `oauth_id` (the caller's Keycloak subject).

    The bytes relayed are never captured, only counted. `invocation_id` and
    `user_agent` come from the client and are untrusted: grouping and display
    only."""

    container_port: int

    harbor_slug: str

    phase: PortForwardPhase

    port_name: str

    principal_kind: PortForwardPrincipalKind

    relay_boot_id: UUID
    """One id per relay process."""

    relay_replica: str
    """The relay pod's name."""

    resource_id: str
    """`<harbor_slug>/<target_id>`, the target's HRN path, named
    `resource_id` so the audit-log API's existing
    `event->'data'->>'resource_id'` filter reaches this event."""

    session_id: UUID
    """The server-side session id (UUID v7)."""

    target_id: UUID

    target_kind: str
    """`virtual_machine` in tranche T1."""

    bytes_from_guest: int | None = None

    bytes_to_guest: int | None = None

    client_id: str | None = None
    """The service account's Keycloak client id, for a service account."""

    duration_seconds: int | None = None
    """`active` (so far) and `closed`."""

    end_reason: PortForwardEndReason | None = None

    invocation_id: str | None = None
    """The `hfctl` invocation that opened the session (client header)."""

    service_account_id: UUID | None = None
    """The service account's console id, for a service account."""

    token_refreshes: int | None = None

    user_agent: str | None = None
    """`opened` only."""
