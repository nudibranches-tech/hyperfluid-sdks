# this file is @generated
import typing as t

from ..serialization import StrEnum


class VolumeBackupPointPhase(StrEnum):
    """The values of `VolumeBackupPointPhase`; others are kept as received."""

    PENDING = "Pending"
    SNAPSHOTTING = "Snapshotting"
    UPLOADING = "Uploading"
    COMPLETED = "Completed"
    FAILED = "Failed"
    EXPIRED = "Expired"


VolumeBackupPointPhaseLiteral: t.TypeAlias = t.Literal[
    "Pending", "Snapshotting", "Uploading", "Completed", "Failed", "Expired"
]
"""The values of :class:`VolumeBackupPointPhase`, which arguments take as plain strings too."""
