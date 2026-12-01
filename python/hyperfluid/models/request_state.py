# this file is @generated
import typing as t

from ..serialization import StrEnum


class RequestState(StrEnum):
    """The values of `RequestState`; others are kept as received."""

    PENDING = "pending"
    PARTIALLY_APPROVED = "partially_approved"
    ESCALATED = "escalated"
    APPROVED = "approved"
    APPLIED = "applied"
    APPLY_FAILED = "apply_failed"
    CLOSED = "closed"


RequestStateLiteral: t.TypeAlias = t.Literal[
    "pending",
    "partially_approved",
    "escalated",
    "approved",
    "applied",
    "apply_failed",
    "closed",
]
"""The values of :class:`RequestState`, which arguments take as plain strings too."""
