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
    """One message in a thread."""

    author_display: str

    author_kind: MessageAuthorKind

    body_markdown: str

    created_at: datetime

    id: UUID

    ticket_id: UUID
