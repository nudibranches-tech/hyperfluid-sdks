# this file is @generated
import typing as t

from ..serialization import StrEnum


class MessageAuthorKind(StrEnum):
    """Which side of the boundary wrote a message. This — not a flag on the
    request — is what the derived status transition reads."""

    ORG_USER = "org_user"
    PLATFORM_ADMIN = "platform_admin"
    SYSTEM = "system"


MessageAuthorKindLiteral: t.TypeAlias = t.Literal[
    "org_user", "platform_admin", "system"
]
"""The values of :class:`MessageAuthorKind`, which arguments take as plain strings too."""
