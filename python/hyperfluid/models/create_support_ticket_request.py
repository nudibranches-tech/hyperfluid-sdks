# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .ticket_category import TicketCategory, TicketCategoryLiteral
    from .ticket_priority import TicketPriority, TicketPriorityLiteral


@dataclasses.dataclass(kw_only=True)
class CreateSupportTicketRequest(BaseModel):
    """Opening a ticket. No `status` and no assignee by construction — both are
    decided by the conversation and by the platform team, never by the form."""

    body_markdown: str

    subject: str

    category: TicketCategory | TicketCategoryLiteral | None | Unset = UNSET

    harbor_id: UUID | None | Unset = UNSET
    """Context carried from the page the reporter was on. Everything here is
    shown to them on the form before the ticket is sent — the console
    collects nothing the customer has not seen."""

    hyperfluid_version: str | None | Unset = UNSET

    locale: str | None | Unset = UNSET
    """Locale of the reporter's browser, as a language tag (`fr-FR`)."""

    priority: TicketPriority | TicketPriorityLiteral | None | Unset = UNSET

    resource_id: str | None | Unset = UNSET

    resource_kind: str | None | Unset = UNSET

    route: str | None | Unset = UNSET
    """Path of the console page the reporter came from."""


class _CreateSupportTicketRequestParamRequired(t.TypedDict):
    body_markdown: str

    subject: str


class CreateSupportTicketRequestParam(
    _CreateSupportTicketRequestParamRequired, total=False
):
    """The JSON of :class:`CreateSupportTicketRequest` as a dict, keyed by its JSON names: methods take either."""

    category: TicketCategory | TicketCategoryLiteral | None

    harbor_id: UUID | None
    """Context carried from the page the reporter was on. Everything here is
    shown to them on the form before the ticket is sent — the console
    collects nothing the customer has not seen."""

    hyperfluid_version: str | None

    locale: str | None
    """Locale of the reporter's browser, as a language tag (`fr-FR`)."""

    priority: TicketPriority | TicketPriorityLiteral | None

    resource_id: str | None

    resource_kind: str | None

    route: str | None
    """Path of the console page the reporter came from."""
