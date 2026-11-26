# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .volume_backup_input import VolumeBackupInput, VolumeBackupInputParam


@dataclasses.dataclass(kw_only=True)
class CreateVolumeCrdRequestBody(BaseModel):
    """The `CreateVolumeCrdRequestBody` object."""

    name: str
    """Volume name, the `HfVolume`'s `metadata.name`: a lowercase DNS-1123
    label of 1 to 57 characters, so that `hfvol-<name>` still fits a
    Kubernetes name. Unique in the environment."""

    size_gib: int
    """Size in GiB, 1 to 65536. A volume can only grow afterwards."""

    description: str | None | Unset = UNSET
    """Optional description, at most 500 characters."""

    volume_backend: str | None | Unset = UNSET
    """The volume backend to place the volume on. Absent lets the platform
    choose (the environment, organization or platform default)."""

    volume_backup: VolumeBackupInput | VolumeBackupInputParam | None | Unset = UNSET


class _CreateVolumeCrdRequestBodyParamRequired(t.TypedDict):
    name: str
    """Volume name, the `HfVolume`'s `metadata.name`: a lowercase DNS-1123
    label of 1 to 57 characters, so that `hfvol-<name>` still fits a
    Kubernetes name. Unique in the environment."""

    size_gib: int
    """Size in GiB, 1 to 65536. A volume can only grow afterwards."""


class CreateVolumeCrdRequestBodyParam(
    _CreateVolumeCrdRequestBodyParamRequired, total=False
):
    """The JSON of :class:`CreateVolumeCrdRequestBody` as a dict, keyed by its JSON names: methods take either."""

    description: str | None
    """Optional description, at most 500 characters."""

    volume_backend: str | None
    """The volume backend to place the volume on. Absent lets the platform
    choose (the environment, organization or platform default)."""

    volume_backup: VolumeBackupInput | VolumeBackupInputParam | None
