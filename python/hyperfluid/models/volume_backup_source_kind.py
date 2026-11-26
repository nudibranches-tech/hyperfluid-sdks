# this file is @generated
import typing as t

from ..serialization import StrEnum


class VolumeBackupSourceKind(StrEnum):
    """What a volume belongs to."""

    CONTAINER_APP = "ContainerApp"
    DEV_WORKSTATION = "DevWorkstation"
    COMPUTE_DOCK = "ComputeDock"
    HF_VIRTUAL_MACHINE = "HfVirtualMachine"
    HF_VOLUME = "HfVolume"


VolumeBackupSourceKindLiteral: t.TypeAlias = t.Literal[
    "ContainerApp", "DevWorkstation", "ComputeDock", "HfVirtualMachine", "HfVolume"
]
"""The values of :class:`VolumeBackupSourceKind`, which arguments take as plain strings too."""
