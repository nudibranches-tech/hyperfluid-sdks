# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .auto_suspend_input import AutoSuspendInput, AutoSuspendInputParam
    from .partition_input import PartitionInput, PartitionInputParam
    from .volume_backup_input import VolumeBackupInput, VolumeBackupInputParam


@dataclasses.dataclass(kw_only=True)
class PatchComputeDockCrdRequestBody(BaseModel):
    """The `PatchComputeDockCrdRequestBody` object."""

    auto_suspend: AutoSuspendInput | AutoSuspendInputParam | None | Unset = UNSET

    description: str | None | Unset = UNSET
    """Optional description."""

    enabled: bool | None | Unset = UNSET
    """Suspend (`false`) or resume (`true`) the cluster. Absent leaves it as-is."""

    home_size: str | None | Unset = UNSET
    """Replace the shared `/home` size (K8s `Quantity`). Absent leaves it as-is."""

    partitions: t.Sequence[PartitionInput | PartitionInputParam] | None | Unset = UNSET
    """Replace the partition set (full replace). Absent leaves it as-is; an
    empty array is rejected — a dock must keep at least one partition."""

    tags: list[str] | None | Unset = UNSET
    """User-defined tags, under the platform tag
    rule; a tag already stored on the dock is accepted as it is."""

    version: str | None | Unset = UNSET
    """Replace the Slurm image tag. Absent leaves it as-is."""

    volume_backup: VolumeBackupInput | VolumeBackupInputParam | None | Unset = UNSET


class PatchComputeDockCrdRequestBodyParam(t.TypedDict, total=False):
    """The JSON of :class:`PatchComputeDockCrdRequestBody` as a dict, keyed by its JSON names: methods take either."""

    auto_suspend: AutoSuspendInput | AutoSuspendInputParam | None

    description: str | None
    """Optional description."""

    enabled: bool | None
    """Suspend (`false`) or resume (`true`) the cluster. Absent leaves it as-is."""

    home_size: str | None
    """Replace the shared `/home` size (K8s `Quantity`). Absent leaves it as-is."""

    partitions: t.Sequence[PartitionInput | PartitionInputParam] | None
    """Replace the partition set (full replace). Absent leaves it as-is; an
    empty array is rejected — a dock must keep at least one partition."""

    tags: list[str] | None
    """User-defined tags, under the platform tag
    rule; a tag already stored on the dock is accepted as it is."""

    version: str | None
    """Replace the Slurm image tag. Absent leaves it as-is."""

    volume_backup: VolumeBackupInput | VolumeBackupInputParam | None
