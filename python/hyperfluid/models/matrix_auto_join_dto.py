# this file is @generated
import typing as t

from ..serialization import StrEnum


class MatrixAutoJoinDto(StrEnum):
    """Which invitations the bot accepts."""

    ALLOWLISTED = "allowlisted"
    INVITED = "invited"
    NEVER = "never"


MatrixAutoJoinDtoLiteral: t.TypeAlias = t.Literal["allowlisted", "invited", "never"]
"""The values of :class:`MatrixAutoJoinDto`, which arguments take as plain strings too."""
