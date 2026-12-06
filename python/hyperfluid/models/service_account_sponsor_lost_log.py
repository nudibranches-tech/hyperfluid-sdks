# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ServiceAccountSponsorLostLog(BaseModel):
    """The sponsor of a service account is gone (no user, no longer a member) or no
    longer holds `service_account:update` on it (ADR-0077 cycle 2, B20). One
    record per account, when the sponsor watch first notices."""

    organization_id: UUID

    reason: str
    """`no_sponsor`, `left_organization` or `cannot_update_account`."""

    service_account_id: UUID

    sponsor_id: UUID | None = None
    """The sponsor who was lost; absent when the user row is gone."""
