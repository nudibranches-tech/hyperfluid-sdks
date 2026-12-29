# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ConsoleAuthzDecisionLog(BaseModel):
    """One access decision of the console, as the audit log stores and shows it
    (`console_authz_decision`)."""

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
    """The principal's subject: a user's OIDC `sub`, or a service account's `client_id`."""

    client_id: str | None = None

    resource_id: str | None = None
    """The `<id>` segment of the HRN (empty for collection/type-level requests)."""

    resource_type: str | None = None
    """The `<resource_type>` half of the action key, e.g. `secret`."""

    span_id: str | None = None

    trace_id: str | None = None
