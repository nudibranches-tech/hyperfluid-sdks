# this file is @generated
import typing as t

from ..serialization import StrEnum


class ArchiveOperationStatus(StrEnum):
    """The values of `ArchiveOperationStatus`; others are kept as received."""

    PENDING = "pending"
    PROCESSING = "processing"
    COMPLETED = "completed"
    FAILED = "failed"
    EXPIRED = "expired"


ArchiveOperationStatusLiteral: t.TypeAlias = t.Literal[
    "pending", "processing", "completed", "failed", "expired"
]
"""The values of :class:`ArchiveOperationStatus`, which arguments take as plain strings too."""
