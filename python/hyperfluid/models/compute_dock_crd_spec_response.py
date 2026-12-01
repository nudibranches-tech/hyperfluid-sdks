# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .compute_dock_crd_partition import ComputeDockCrdPartition
    from .effective_volume_backend import EffectiveVolumeBackend


@dataclasses.dataclass(kw_only=True)
class ComputeDockCrdSpecResponse(BaseModel):
    """The `ComputeDockCrdSpecResponse` object."""

    accounting_enabled: bool

    auto_suspend_enabled: bool

    enabled: bool

    engine: str

    home_size: str

    login_enabled: bool

    login_replicas: int

    partitions: list[ComputeDockCrdPartition]

    rest_api_enabled: bool

    rest_api_replicas: int

    volume_backup_enabled: bool
    """Whether the shared `/home` is backed up (`spec.volumeBackup`)."""

    auto_suspend_idle_minutes: int | None = None

    effective_volume_backend: EffectiveVolumeBackend | None = None

    home_storage_class: str | None = None

    version: str | None = None

    volume_backup_target: str | None = None
    """The backup target (its name) the `/home` points go to, `null` for the platform's."""
