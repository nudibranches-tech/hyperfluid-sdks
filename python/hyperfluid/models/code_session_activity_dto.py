# this file is @generated
import typing as t

from ..serialization import StrEnum


class CodeSessionActivityDto(StrEnum):
    """The values of `CodeSessionActivityDto`; others are kept as received."""

    WORKING = "working"
    WAITING = "waiting"
    BACKGROUND = "background"
    IDLE = "idle"


CodeSessionActivityDtoLiteral: t.TypeAlias = t.Literal[
    "working", "waiting", "background", "idle"
]
"""The values of :class:`CodeSessionActivityDto`, which arguments take as plain strings too."""
