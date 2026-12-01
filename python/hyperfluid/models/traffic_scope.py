# this file is @generated
import typing as t

from ..serialization import StrEnum


class TrafficScope(StrEnum):
    """What a traffic series of an edge counts."""

    PAIR = "pair"
    SOURCE_TO_WORLD = "source_to_world"
    INTO_DESTINATION = "into_destination"
    UNSUPPORTED = "unsupported"


TrafficScopeLiteral: t.TypeAlias = t.Literal[
    "pair", "source_to_world", "into_destination", "unsupported"
]
"""The values of :class:`TrafficScope`, which arguments take as plain strings too."""
