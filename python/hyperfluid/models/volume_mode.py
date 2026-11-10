# this file is @generated
import typing as t

from ..serialization import StrEnum


class VolumeMode(StrEnum):
    """A volume mode a StorageClass's driver serves, Kubernetes spelling on the
    wire."""

    FILESYSTEM = "Filesystem"
    BLOCK = "Block"


VolumeModeLiteral: t.TypeAlias = t.Literal["Filesystem", "Block"]
"""The values of :class:`VolumeMode`, which arguments take as plain strings too."""
