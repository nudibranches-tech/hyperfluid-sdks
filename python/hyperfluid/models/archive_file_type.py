# this file is @generated
import typing as t

from ..serialization import StrEnum


class ArchiveFileType(StrEnum):
    """The values of `ArchiveFileType`; others are kept as received."""

    APPLICATION_ZIP = "application/zip"


ArchiveFileTypeLiteral: t.TypeAlias = t.Literal["application/zip"]
"""The values of :class:`ArchiveFileType`, which arguments take as plain strings too."""
