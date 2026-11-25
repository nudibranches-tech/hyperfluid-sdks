# this file is @generated
import typing as t

from ..serialization import StrEnum


class MatrixBotRoomState(StrEnum):
    """Where the bot stands in one of its rooms."""

    JOINED = "joined"
    INVITED = "invited"
    MISSING = "missing"
    CANNOT_POST = "cannot_post"
    UNKNOWN = "unknown"


MatrixBotRoomStateLiteral: t.TypeAlias = t.Literal[
    "joined", "invited", "missing", "cannot_post", "unknown"
]
"""The values of :class:`MatrixBotRoomState`, which arguments take as plain strings too."""
