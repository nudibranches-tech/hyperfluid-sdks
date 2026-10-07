# this file is @generated
import typing as t

from ..serialization import StrEnum


class ArchiveOperationType(StrEnum):
    """The values of `ArchiveOperationType`; others are kept as received."""

    IMPORT = "import"
    EXPORT = "export"


ArchiveOperationTypeLiteral: t.TypeAlias = t.Literal["import", "export"]
"""The values of :class:`ArchiveOperationType`, which arguments take as plain strings too."""
