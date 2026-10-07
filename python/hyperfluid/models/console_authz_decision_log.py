# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ConsoleAuthzDecisionLog(BaseModel):
    """Structured projection of a **control-plane** (console) authorization decision,
    distilled from the raw OPA decision log for `console/authz/decision`. This is
    the `event` payload stored for the `console_authz_decision` audit-log type and
    rendered by the audit-log UI.

    `organization_id` is the trusted scoping key (set by the PEP from the
    authenticated request, never the client). Per-org isolation on read relies on
    it: the read path filters `WHERE organization_id = $1` after an `is_viewer`
    check, so a correctly-attributed org here is what prevents cross-org leakage."""

    action: str
    """The requested action key, e.g. `secret:create`."""

    allow: bool
    """The decision outcome — `true` = allowed, `false` = denied."""

    decision_id: str

    organization_id: UUID

    principal_kind: str
    """"user" | "service_account" | "unknown"."""

    resource_hrn: str
    """Canonical resource name the request targeted, `hrn:<org>:<type>:<id>`."""

    subject: str
    """The principal's OPA subject (a user's OIDC `sub`, or a service account's
    `client_id`)."""

    client_id: str | None = None

    resource_id: str | None = None
    """The `<id>` segment of the HRN (empty for collection/type-level requests)."""

    resource_type: str | None = None
    """The `<resource_type>` half of the action key, e.g. `secret`."""

    span_id: str | None = None

    trace_id: str | None = None
