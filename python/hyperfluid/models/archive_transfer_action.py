# this file is @generated
import typing as t

from ..serialization import StrEnum


class ArchiveTransferAction(StrEnum):
    """What happened to an archive transfer."""

    EXPORT_REQUESTED = "export_requested"
    IMPORT_REQUESTED = "import_requested"
    DOWNLOADED = "downloaded"
    EXPIRED = "expired"


ArchiveTransferActionLiteral: t.TypeAlias = t.Literal[
    "export_requested", "import_requested", "downloaded", "expired"
]
"""The values of :class:`ArchiveTransferAction`, which arguments take as plain strings too."""
