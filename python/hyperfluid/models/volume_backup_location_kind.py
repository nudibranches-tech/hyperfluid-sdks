# this file is @generated
import typing as t

from ..serialization import StrEnum


class VolumeBackupLocationKind(StrEnum):
    """Where points are kept: the environment's own object storage, the platform's external
    backup target, or the backup target the app or workstation picked."""

    IN_CLUSTER = "InCluster"
    EXTERNAL = "External"
    TARGET = "Target"


VolumeBackupLocationKindLiteral: t.TypeAlias = t.Literal[
    "InCluster", "External", "Target"
]
"""The values of :class:`VolumeBackupLocationKind`, which arguments take as plain strings too."""
