# this file is @generated
import typing as t

from ..serialization import StrEnum


class MatrixUnencryptedRoomsDto(StrEnum):
    """Whether the bot answers in unencrypted rooms."""

    NEVER = "never"
    ALLOWLISTED = "allowlisted"
    ANY = "any"


MatrixUnencryptedRoomsDtoLiteral: t.TypeAlias = t.Literal["never", "allowlisted", "any"]
"""The values of :class:`MatrixUnencryptedRoomsDto`, which arguments take as plain strings too."""
