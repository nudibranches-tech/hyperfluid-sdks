# this file is @generated
import typing as t

from ..serialization import StrEnum


class ArchiveOperationType(StrEnum):
    """The values of `ArchiveOperationType`; others are kept as received."""

    IMPORT = "import"
    EXPORT = "export"
    COPY = "copy"
    MOVE = "move"


ArchiveOperationTypeLiteral: t.TypeAlias = t.Literal["import", "export", "copy", "move"]
"""The values of :class:`ArchiveOperationType`, which arguments take as plain strings too."""
