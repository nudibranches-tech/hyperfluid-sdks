# this file is @generated
import typing as t

from ..serialization import StrEnum


class AtlasEntryKind(StrEnum):
    """The values of `AtlasEntryKind`; others are kept as received."""

    BOOKMARK = "bookmark"
    NOTE = "note"
    PROGRESS = "progress"
    COLLECTION = "collection"
    PROCEDURE = "procedure"


AtlasEntryKindLiteral: t.TypeAlias = t.Literal[
    "bookmark", "note", "progress", "collection", "procedure"
]
"""The values of :class:`AtlasEntryKind`, which arguments take as plain strings too."""
