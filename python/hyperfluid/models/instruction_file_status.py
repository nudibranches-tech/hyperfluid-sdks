# this file is @generated
import typing as t

from ..serialization import StrEnum


class InstructionFileStatus(StrEnum):
    """How a run changed a file."""

    ADDED = "added"
    MODIFIED = "modified"
    REMOVED = "removed"
    RENAMED = "renamed"


InstructionFileStatusLiteral: t.TypeAlias = t.Literal[
    "added", "modified", "removed", "renamed"
]
"""The values of :class:`InstructionFileStatus`, which arguments take as plain strings too."""
