# this file is @generated
import typing as t

from ..serialization import StrEnum


class TicketCategory(StrEnum):
    """What the ticket is about, chosen by the reporter. Used to route triage, not
    to change behaviour."""

    TECHNICAL = "technical"
    BILLING = "billing"
    QUOTA = "quota"
    BUG = "bug"
    FEATURE_REQUEST = "feature_request"
    OTHER = "other"


TicketCategoryLiteral: t.TypeAlias = t.Literal[
    "technical", "billing", "quota", "bug", "feature_request", "other"
]
"""The values of :class:`TicketCategory`, which arguments take as plain strings too."""
