# this file is @generated
import typing as t

from ..serialization import StrEnum


class TranscriptShape(StrEnum):
    """Which stored shape a transcript has."""

    PARTS = "parts"
    CODE = "code"


TranscriptShapeLiteral: t.TypeAlias = t.Literal["parts", "code"]
"""The values of :class:`TranscriptShape`, which arguments take as plain strings too."""
