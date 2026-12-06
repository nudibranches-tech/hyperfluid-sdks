# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ServiceAccountSponsorChangedLog(BaseModel):
    """The sponsor of a service account changed (ADR-0077 cycle 2, B18)."""

    changed_by: str
    """`user:<id>` or `service_account:<id>` of whoever made the change."""

    organization_id: UUID

    removed_grants: int
    """Request-born grants of the account the new sponsor does not hold, which
    the change removed."""

    service_account_id: UUID

    sponsor_id: UUID
    """The sponsor after."""

    previous_sponsor_id: UUID | None = None
    """The sponsor before, absent when the account had none."""
