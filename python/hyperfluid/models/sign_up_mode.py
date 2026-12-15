# this file is @generated
import typing as t

from ..serialization import StrEnum


class SignUpMode(StrEnum):
    """The values of `SignUpMode`; others are kept as received."""

    OPEN = "Open"
    INVITE_ONLY = "InviteOnly"
    DISABLED = "Disabled"


SignUpModeLiteral: t.TypeAlias = t.Literal["Open", "InviteOnly", "Disabled"]
"""The values of :class:`SignUpMode`, which arguments take as plain strings too."""
