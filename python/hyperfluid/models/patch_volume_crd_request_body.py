# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .volume_backup_input import VolumeBackupInput, VolumeBackupInputParam


@dataclasses.dataclass(kw_only=True)
class PatchVolumeCrdRequestBody(BaseModel):
    """The `PatchVolumeCrdRequestBody` object."""

    description: str | None | Unset = UNSET
    """The new description, at most 500 characters. An empty string clears it."""

    size_gib: int | None | Unset = UNSET
    """The new size in GiB. A volume can only grow, and only when its storage
    class supports expansion."""

    volume_backup: VolumeBackupInput | VolumeBackupInputParam | None | Unset = UNSET


class PatchVolumeCrdRequestBodyParam(t.TypedDict, total=False):
    """The JSON of :class:`PatchVolumeCrdRequestBody` as a dict, keyed by its JSON names: methods take either."""

    description: str | None
    """The new description, at most 500 characters. An empty string clears it."""

    size_gib: int | None
    """The new size in GiB. A volume can only grow, and only when its storage
    class supports expansion."""

    volume_backup: VolumeBackupInput | VolumeBackupInputParam | None
