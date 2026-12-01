# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AccessBinding(BaseModel):
    """One access binding at a resource scope, for the resource-anchored "Access"
    view (who can do what *here*). A flattened `grants` row joined with the
    principal's display name and the role/permission name, so the UI can list
    bindings on a resource without N per-principal lookups. Each binding is a
    `grants` row, so `grant_id` is what the delete-grant endpoint revokes."""

    effect: str
    """`"allow"` | `"deny"`."""

    grant_id: UUID
    """The `grants` row id — pass to the delete-grant endpoint to revoke."""

    principal_id: UUID

    principal_name: str
    """Human-readable principal: a user's email or a service account's name
    (falls back to the id for an orphaned row)."""

    principal_type: str
    """`"user"` | `"service_account"`."""

    expires_at: datetime | None = None
    """When set, the binding is temporary and ends at this instant."""

    inherited: bool | None = None
    """`true` when the binding is not attached to exactly this resource but
    reaches it through inheritance — an org-wide grant, an ancestor folder,
    or a covering wildcard. Inherited bindings are read-only on this resource
    (managed on the ancestor they are attached to). Only populated by the
    inheritance-aware listing; defaults to `false` for the exact-scope list."""

    permission_id: UUID | None = None
    """Set when the binding confers a single permission; `permission_key` is its
    `resource:action` label."""

    permission_key: str | None = None

    resource_uuid: UUID | None = None
    """Attached-tier anchor: the concrete resource id when bound from the
    resource itself (survives a slug rename). `None` = pattern-tier."""

    role_id: UUID | None = None
    """Set when the binding confers a whole role bundle; `role_name` is its label."""

    role_name: str | None = None

    scope_path: str | None = None
    """The resource path the binding is scoped to (matches the query `scope_path`)."""

    source_request_id: UUID | None = None
    """The access request (ADR-0077) that produced the binding, if any."""
