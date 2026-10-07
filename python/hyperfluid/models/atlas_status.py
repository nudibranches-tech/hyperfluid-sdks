# this file is @generated
import typing as t

from ..serialization import StrEnum


class AtlasStatus(StrEnum):
    """The values of `AtlasStatus`; others are kept as received."""

    DRAFT = "draft"
    PUBLISHED = "published"
    IN_PROGRESS = "in_progress"
    COMPLETED = "completed"


AtlasStatusLiteral: t.TypeAlias = t.Literal[
    "draft", "published", "in_progress", "completed"
]
"""The values of :class:`AtlasStatus`, which arguments take as plain strings too."""
