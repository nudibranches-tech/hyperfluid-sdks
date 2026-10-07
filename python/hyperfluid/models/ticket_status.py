# this file is @generated
import typing as t

from ..serialization import StrEnum


class TicketStatus(StrEnum):
    """Where a ticket stands, from the point of view of who owes the next move.

    Not settable by a tenant and not settable by an admin except through the
    explicit transitions: the value is otherwise derived from who wrote last
    (see [`super::service`]). A hand-maintained status column stops describing
    anything within a month."""

    OPEN = "open"
    PENDING_SUPPORT = "pending_support"
    PENDING_CUSTOMER = "pending_customer"
    RESOLVED = "resolved"
    CLOSED = "closed"


TicketStatusLiteral: t.TypeAlias = t.Literal[
    "open", "pending_support", "pending_customer", "resolved", "closed"
]
"""The values of :class:`TicketStatus`, which arguments take as plain strings too."""
