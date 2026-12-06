# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ServiceAccountSponsor(BaseModel):
    """The sponsor of a service account."""

    removed_grants: int
    """Request-born grants of the account the change removed because the new
    sponsor does not hold them; zero on a read."""

    display: str | None = None
    """The sponsor's name, their address when the profile carries no name."""

    lost_at: datetime | None = None
    """When the sponsor was found gone or no longer able to manage the account."""

    since: datetime | None = None
    """Since when this member is the sponsor."""

    user_id: UUID | None = None
    """The sponsor's `users.id`; absent when the account has none (never
    recorded, or the sponsor's user is gone)."""
