# this file is @generated
import typing as t

from ..serialization import StrEnum


class TranscriptRole(StrEnum):
    """Who wrote a message of the session."""

    PROMPT = "prompt"
    BUILDER = "builder"


TranscriptRoleLiteral: t.TypeAlias = t.Literal["prompt", "builder"]
"""The values of :class:`TranscriptRole`, which arguments take as plain strings too."""
