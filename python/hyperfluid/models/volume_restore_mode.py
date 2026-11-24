# this file is @generated
import typing as t

from ..serialization import StrEnum


class VolumeRestoreMode(StrEnum):
    """How the volume comes back."""

    IN_PLACE = "InPlace"
    NEW_CLAIM = "NewClaim"


VolumeRestoreModeLiteral: t.TypeAlias = t.Literal["InPlace", "NewClaim"]
"""The values of :class:`VolumeRestoreMode`, which arguments take as plain strings too."""
