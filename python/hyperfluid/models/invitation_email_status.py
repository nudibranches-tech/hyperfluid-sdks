# this file is @generated
import typing as t

from ..serialization import StrEnum


class InvitationEmailStatus(StrEnum):
    """Outcome of the latest attempt to e-mail an invitation.

    Records *our* attempt only: `sent` means the SMTP relay accepted the
    message, not that it reached the mailbox (bounces are not tracked)."""

    PENDING = "pending"
    SENT = "sent"
    FAILED = "failed"
    NOT_CONFIGURED = "not_configured"


InvitationEmailStatusLiteral: t.TypeAlias = t.Literal[
    "pending", "sent", "failed", "not_configured"
]
"""The values of :class:`InvitationEmailStatus`, which arguments take as plain strings too."""
