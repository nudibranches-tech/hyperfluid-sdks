# this file is @generated
import typing as t

from ..serialization import StrEnum


class InvitationKind(StrEnum):
    """What accepting an invitation does to its organization."""

    MEMBER = "member"
    OWNER = "owner"


InvitationKindLiteral: t.TypeAlias = t.Literal["member", "owner"]
"""The values of :class:`InvitationKind`, which arguments take as plain strings too."""
