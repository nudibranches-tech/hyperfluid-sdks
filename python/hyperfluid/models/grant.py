# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class Grant(BaseModel):
    """A persisted authorization grant. Exactly one of `role_id` / `permission_id`
    is set (role-bundle grant vs fine-grained grant). The resource *type* is not
    stored: it is derived from each permission's family at projection time, so a
    grant can't drift from the permission it gates."""

    created_at: datetime
    """When the row was written."""

    effect: str
    """`"allow"` | `"deny"`."""

    id: UUID

    organization_id: UUID

    principal_id: UUID

    principal_type: str
    """`"user"` | `"service_account"`."""

    condition: t.Any = None
    """Optional principal-attribute condition (JSONB), echoed verbatim."""

    created_by: str | None = None
    """Who wrote it: `user:<id>`, `service_account:<id>`, `request:<id>` or
    `system`. `None` for a row that predates the column."""

    expires_at: datetime | None = None
    """When set, the grant is temporary: every reader ignores it from this
    instant on and a job deletes it afterwards. Only a plain, unconditional
    allow can expire (`grants_expiring_is_plain_allow`)."""

    permission_id: UUID | None = None

    resource_uuid: UUID | None = None
    """Two-tier key. `Some` = ATTACHED tier: bound to one concrete resource by
    its immutable DB id, so it survives a slug rename and is cascade-GC'd by
    exact uuid match on that resource's delete (and `scope_path` is that
    resource's exact path, never a wildcard). `None` = PATTERN tier: keyed
    only by `scope_path`. Never enters the OPA projection — GC/identity only."""

    role_id: UUID | None = None

    scope_path: str | None = None
    """A path in the org's resource tree the grant is scoped to: exact, an
    ancestor folder (matches descendants), or a `*`-suffixed wildcard. `None`
    = org-wide. The enforcement key the OPA projection composes into an HRN."""

    source_request_id: UUID | None = None
    """The access request (ADR-0077) that produced this grant, if any."""
