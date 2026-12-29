# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ManagedPostgresqlIdentityRolePasswordClearedLog(BaseModel):
    """The platform removed a password from one of its own roles in a managed
    PostgreSQL database: one it had not set there, on a
    member's role or on the shared one of their level. PostgreSQL does not say
    who set it, so the entry names the role only."""

    harbor_id: UUID

    managed_postgresql_id: UUID

    organization_id: UUID

    role_name: str
