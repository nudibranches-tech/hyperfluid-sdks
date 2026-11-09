# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .ticket_status import TicketStatus, TicketStatusLiteral


@dataclasses.dataclass(kw_only=True)
class UpdateTicketStatusRequest(BaseModel):
    """The explicit transitions a tenant may drive: resolve, close, or reopen.
    `pending_support`/`pending_customer` are derived from the conversation and
    are rejected here."""

    status: TicketStatus | TicketStatusLiteral


class UpdateTicketStatusRequestParam(t.TypedDict):
    """The JSON of :class:`UpdateTicketStatusRequest` as a dict, keyed by its JSON names: methods take either."""

    status: TicketStatus | TicketStatusLiteral
