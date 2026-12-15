# this file is @generated
import typing as t

from ..serialization import StrEnum


class CodeFileStatus(StrEnum):
    """What a commit did to a file."""

    ADDED = "added"
    MODIFIED = "modified"
    REMOVED = "removed"
    RENAMED = "renamed"


CodeFileStatusLiteral: t.TypeAlias = t.Literal[
    "added", "modified", "removed", "renamed"
]
"""The values of :class:`CodeFileStatus`, which arguments take as plain strings too."""
