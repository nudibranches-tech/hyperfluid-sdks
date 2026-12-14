# this file is @generated
import typing as t

from ..serialization import StrEnum


class DiffStatus(StrEnum):
    """How a screen-state at one width moved."""

    CHANGED = "changed"
    ADDED = "added"
    REMOVED = "removed"
    UNCHANGED = "unchanged"
    NOT_COMPARED = "not_compared"


DiffStatusLiteral: t.TypeAlias = t.Literal[
    "changed", "added", "removed", "unchanged", "not_compared"
]
"""The values of :class:`DiffStatus`, which arguments take as plain strings too."""
