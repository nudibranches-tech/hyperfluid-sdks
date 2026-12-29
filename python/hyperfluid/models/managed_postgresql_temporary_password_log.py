# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ManagedPostgresqlTemporaryPasswordLog(BaseModel):
    """A member asked for a temporary password for a managed PostgreSQL database,
    or gave it up. Neither the password nor its verifier is here:
    the console never has the first."""

    actor: UUID
    """Id of the member who acted, the same value as the entry's `oauth_id`."""

    harbor_id: UUID

    managed_postgresql_id: UUID

    organization_id: UUID

    role_name: str

    expires_at: datetime | None = None
    """When the password ends by itself; `null` when it was given up."""
