# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SponsoredAccessRemovedLog(BaseModel):
    """A request-born grant of a service account was removed because its sponsor
    does not hold the access it gives (ADR-0077 cycle 2, B18)."""

    grant_ids: list[UUID]

    organization_id: UUID

    reason: str
    """`sponsor_changed`: the new sponsor does not hold it. `sponsor_no_longer_holds`:
    the sponsor lost it. `sponsor_gone`: the sponsor left and the access is sensitive.
    `sponsor_gone_grace_over`: the sponsor left and 14 days went by."""

    service_account_id: UUID
