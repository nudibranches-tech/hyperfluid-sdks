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
class SupportTicketMessageResponse(BaseModel):
    """One message in a thread.

    There is no `internal_note` field, and that is deliberate: the tenant read
    filters internal notes out in SQL, so a flag here could only ever be
    `false` — and publishing it would invite a future caller to trust it
    instead of the query."""

    author_display: str

    author_kind: MessageAuthorKind

    body_markdown: str

    created_at: datetime

    id: UUID

    ticket_id: UUID
