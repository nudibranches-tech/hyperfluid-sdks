# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class DirectAccessChangeAcknowledgedLog(BaseModel):
    """A member acknowledged a change of access made outside a request (ADR-0077
    cycle 2, B15). The note the member wrote is untrusted text and stays in the
    change's record, never here."""

    acknowledged_by: UUID
    """`users.id` of the member who acknowledged."""

    change: str
    """What changed, as `direct_access_changed` names it."""

    change_id: UUID
    """The `direct_access_events` row that was acknowledged; the same id the
    `direct_access_changed` event of that change carries."""

    organization_id: UUID

    actor: str | None = None
    """`user:<id>` or `service_account:<id>` of whoever made the change; absent
    for a change of the platform."""
