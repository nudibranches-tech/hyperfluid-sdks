# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .ticket_category import TicketCategory
    from .ticket_priority import TicketPriority
    from .ticket_status import TicketStatus


@dataclasses.dataclass(kw_only=True)
class SupportTicketResponse(BaseModel):
    """One ticket as the tenant sees it.

    Carries no `assigned_admin_sub`: which member of the platform team owns a
    ticket is internal routing, and a customer learning the team's structure
    from a ticket payload is a detail nobody asked to publish. The display name
    on a reply is all the attribution the thread needs."""

    category: TicketCategory

    created_at: datetime

    created_by_display: str

    id: UUID

    last_activity_at: datetime

    organization_id: UUID

    priority: TicketPriority

    reference: str
    """Human-readable handle, `HF-<n>` — what to quote on a call."""

    status: TicketStatus

    subject: str

    updated_at: datetime

    created_by_user_id: UUID | None = None

    harbor_id: UUID | None = None

    hyperfluid_version: str | None = None

    resource_id: str | None = None

    resource_kind: str | None = None
