# this file is @generated
import typing as t

from ..serialization import StrEnum


class DiffLineKind(StrEnum):
    """The values of `DiffLineKind`; others are kept as received."""

    CONTEXT = "context"
    ADDED = "added"
    REMOVED = "removed"


DiffLineKindLiteral: t.TypeAlias = t.Literal["context", "added", "removed"]
"""The values of :class:`DiffLineKind`, which arguments take as plain strings too."""
