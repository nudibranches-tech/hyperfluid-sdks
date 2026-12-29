# this file is @generated
import typing as t

from ..serialization import StrEnum


class InvitationEmailStatus(StrEnum):
    """Outcome of the latest attempt to e-mail an invitation."""

    PENDING = "pending"
    SENT = "sent"
    FAILED = "failed"
    NOT_CONFIGURED = "not_configured"


InvitationEmailStatusLiteral: t.TypeAlias = t.Literal[
    "pending", "sent", "failed", "not_configured"
]
"""The values of :class:`InvitationEmailStatus`, which arguments take as plain strings too."""
