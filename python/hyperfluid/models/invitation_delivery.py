# this file is @generated
import typing as t

from ..serialization import StrEnum


class InvitationDelivery(StrEnum):
    """How an invitation's token reaches the invitee."""

    EMAIL = "email"
    LINK = "link"


InvitationDeliveryLiteral: t.TypeAlias = t.Literal["email", "link"]
"""The values of :class:`InvitationDelivery`, which arguments take as plain strings too."""
