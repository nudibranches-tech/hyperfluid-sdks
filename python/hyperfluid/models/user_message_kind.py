# this file is @generated
import typing as t

from ..serialization import StrEnum


class UserMessageKind(StrEnum):
    """The values of `UserMessageKind`; others are kept as received."""

    QUESTION = "question"
    STEER = "steer"
    FOLLOW_UP = "follow_up"


UserMessageKindLiteral: t.TypeAlias = t.Literal["question", "steer", "follow_up"]
"""The values of :class:`UserMessageKind`, which arguments take as plain strings too."""
