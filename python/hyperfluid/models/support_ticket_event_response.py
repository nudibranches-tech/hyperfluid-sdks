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
    """One timeline entry."""

    actor_display: str

    actor_kind: MessageAuthorKind

    created_at: datetime

    id: UUID

    kind: str

    from_value: str | None = None

    to_value: str | None = None
