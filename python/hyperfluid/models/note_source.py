# this file is @generated
import typing as t

from ..serialization import StrEnum


class NoteSource(StrEnum):
    """The values of `NoteSource`; others are kept as received."""

    AI = "ai"
    HUMAN = "human"


NoteSourceLiteral: t.TypeAlias = t.Literal["ai", "human"]
"""The values of :class:`NoteSource`, which arguments take as plain strings too."""
