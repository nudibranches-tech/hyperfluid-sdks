# this file is @generated
import typing as t

from ..serialization import StrEnum


class TicketPriority(StrEnum):
    """How urgent the reporter (or the triaging admin) says it is. Advisory: it
    orders the queue, it does not gate anything."""

    LOW = "low"
    NORMAL = "normal"
    HIGH = "high"
    URGENT = "urgent"


TicketPriorityLiteral: t.TypeAlias = t.Literal["low", "normal", "high", "urgent"]
"""The values of :class:`TicketPriority`, which arguments take as plain strings too."""
