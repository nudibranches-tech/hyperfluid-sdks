# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AccessRelinquishedLog(BaseModel):
    """The requester gave access back (ADR-0077 cycle 2, B11): the writes of the
    request and of the renewals chained to it were undone on the slot, and the
    renewals still waiting were cancelled in the same transaction."""

    grant_id: UUID
    """The grant the slot was held by."""

    organization_id: UUID

    outcome: str
    """`relinquished` (the grant was deleted) or `reverted` (an earlier writer
    outside the chain still holds the slot, so its end came back)."""

    request_id: UUID
    """The request the member gave back."""

    requester_id: UUID

    cancelled_request_ids: list[UUID] | None = None
    """The open or approved renewals that were cancelled with it."""

    restored_expires_at: datetime | None = None
    """The end the slot went back to, for `reverted`; absent when the earlier
    writer's access has no end."""
