# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .message_author_kind import MessageAuthorKind


@dataclasses.dataclass(kw_only=True)
class SupportTicketEventResponse(BaseModel):
    """One timeline entry.

    On the tenant plane `actor_display` has already been redacted to a generic
    label for a platform actor, and assignment rows are absent entirely — both
    in SQL, by `list_events_for_tenant`. Which member of the platform team
    acted is internal routing, exactly as it is on [`SupportTicketResponse`];
    the timeline is the one surface where that could otherwise leak, because
    `PlatformAdminIdentity::actor()` is an email address."""

    actor_display: str

    actor_kind: MessageAuthorKind

    created_at: datetime

    id: UUID

    kind: str

    from_value: str | None = None

    to_value: str | None = None
