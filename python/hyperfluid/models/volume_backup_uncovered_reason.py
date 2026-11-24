# this file is @generated
import typing as t

from ..serialization import StrEnum


class VolumeBackupUncoveredReason(StrEnum):
    """Why a volume is not backed up, in the tenant's terms: every reason the platform has to fix
    is `PausedByPlatform`, so no operator detail (classes, repositories) leaks."""

    NOT_ENABLED = "NotEnabled"
    DATABASE_VOLUME = "DatabaseVolume"
    BLOCK_VOLUME = "BlockVolume"
    PAUSED_BY_PLATFORM = "PausedByPlatform"
    BACKUP_TARGET_UNAVAILABLE = "BackupTargetUnavailable"


VolumeBackupUncoveredReasonLiteral: t.TypeAlias = t.Literal[
    "NotEnabled",
    "DatabaseVolume",
    "BlockVolume",
    "PausedByPlatform",
    "BackupTargetUnavailable",
]
"""The values of :class:`VolumeBackupUncoveredReason`, which arguments take as plain strings too."""
