# this file is @generated
import typing as t

from ..serialization import StrEnum


class VolumeAccessMode(StrEnum):
    """An access mode a StorageClass's driver serves, Kubernetes spelling on the
    wire."""

    READ_WRITE_ONCE = "ReadWriteOnce"
    READ_WRITE_ONCE_POD = "ReadWriteOncePod"
    READ_WRITE_MANY = "ReadWriteMany"
    READ_ONLY_MANY = "ReadOnlyMany"


VolumeAccessModeLiteral: t.TypeAlias = t.Literal[
    "ReadWriteOnce", "ReadWriteOncePod", "ReadWriteMany", "ReadOnlyMany"
]
"""The values of :class:`VolumeAccessMode`, which arguments take as plain strings too."""
