# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ManagedPostgresqlIdentityLoginLog(BaseModel):
    """The `ManagedPostgresqlIdentityLoginLog` object."""

    actor: UUID
    """The member's validated identity subject, the same value as the entry's `oauth_id`."""

    harbor_id: UUID

    managed_postgresql_id: UUID

    organization_id: UUID

    role_name: str
    """The database role, which the database's log names."""

    level: str | None = None
    """`viewer` or `editor` when they enrolled; `null` when they left."""
