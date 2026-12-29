# this file is @generated
import typing as t

from ..serialization import StrEnum


class TicketStatus(StrEnum):
    """Where a ticket stands, from the point of view of who owes the next move."""

    OPEN = "open"
    PENDING_SUPPORT = "pending_support"
    PENDING_CUSTOMER = "pending_customer"
    RESOLVED = "resolved"
    CLOSED = "closed"


TicketStatusLiteral: t.TypeAlias = t.Literal[
    "open", "pending_support", "pending_customer", "resolved", "closed"
]
"""The values of :class:`TicketStatus`, which arguments take as plain strings too."""
