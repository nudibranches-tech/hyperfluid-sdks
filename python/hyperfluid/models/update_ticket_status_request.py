# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .ticket_status import TicketStatus


@dataclasses.dataclass(kw_only=True)
class UpdateTicketStatusRequest(BaseModel):
    """The explicit transitions a tenant may drive: resolve, close, or reopen.
    `pending_support`/`pending_customer` are derived from the conversation and
    are rejected here."""

    status: TicketStatus
