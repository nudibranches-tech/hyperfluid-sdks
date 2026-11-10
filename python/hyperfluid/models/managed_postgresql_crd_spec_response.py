# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .effective_volume_backend import EffectiveVolumeBackend


@dataclasses.dataclass(kw_only=True)
class ManagedPostgresqlCrdSpecResponse(BaseModel):
    """The `ManagedPostgresqlCrdSpecResponse` object."""

    enable_superuser_access: bool

    engine: str

    expose_to_internet: bool

    has_backup: bool

    has_backup_target: bool
    """Whether the database archives somewhere: its `spec.backupTarget`, or
    the target the platform placed it on. Without one, no backup can run."""

    has_pooler: bool

    instances: int

    platform_placed: bool
    """The platform chooses its backup target (`spec.backupPlacement:
    platform`), whether or not it has placed it on one yet."""

    storage_size: str

    version: str

    backup_retention: str | None = None

    backup_schedule: str | None = None

    cpu_limit: str | None = None

    cpu_request: str | None = None

    effective_volume_backend: EffectiveVolumeBackend | None = None

    memory_limit: str | None = None

    memory_request: str | None = None

    storage_class: str | None = None
