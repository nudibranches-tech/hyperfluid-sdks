# this file is @generated
import typing as t

from ..serialization import StrEnum


class VolumeBackupSourceKind(StrEnum):
    """What a volume belongs to."""

    CONTAINER_APP = "ContainerApp"
    DEV_WORKSTATION = "DevWorkstation"


VolumeBackupSourceKindLiteral: t.TypeAlias = t.Literal["ContainerApp", "DevWorkstation"]
"""The values of :class:`VolumeBackupSourceKind`, which arguments take as plain strings too."""
