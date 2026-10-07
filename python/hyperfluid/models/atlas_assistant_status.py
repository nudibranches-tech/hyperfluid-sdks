# this file is @generated
import typing as t

from ..serialization import StrEnum


class AtlasAssistantStatus(StrEnum):
    """The values of `AtlasAssistantStatus`; others are kept as received."""

    ANSWERED = "answered"
    NO_SOURCES = "no_sources"
    UNAVAILABLE = "unavailable"


AtlasAssistantStatusLiteral: t.TypeAlias = t.Literal[
    "answered", "no_sources", "unavailable"
]
"""The values of :class:`AtlasAssistantStatus`, which arguments take as plain strings too."""
