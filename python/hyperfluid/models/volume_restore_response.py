# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .volume_backup_source_kind import VolumeBackupSourceKind
    from .volume_restore_mode import VolumeRestoreMode
    from .volume_restore_phase import VolumeRestorePhase


@dataclasses.dataclass(kw_only=True)
class VolumeRestoreResponse(BaseModel):
    """One restore."""

    backup_name: str
    """The restore point it brings back."""

    claim_name: str
    """The volume (`PersistentVolumeClaim`) it creates or replaces."""

    consumer_kind: VolumeBackupSourceKind

    consumer_name: str

    hold_retained: bool
    """The restore failed after the old volume was deleted: the volume stays held, and
    `DELETE /volume-restores/{name}` releases it to start with an empty volume."""

    in_flight: bool
    """The restore is not finished yet."""

    mode: VolumeRestoreMode

    name: str
    """The restore's name, unique in its environment."""

    workspace: bool
    """A workstation's restore: only the user who asked sees it."""

    completed_at: datetime | None = None

    created_at: datetime | None = None

    database_name: str | None = None
    """The forge: its database, brought back with the volume."""

    database_target: datetime | None = None
    """The forge: the instant the volume and the database come back to."""

    error: str | None = None
    """Why a failed restore failed, in plain words."""

    phase: VolumeRestorePhase | None = None

    safety_backup_name: str | None = None
    """The point taken of the volume before an `InPlace` restore replaced it."""

    verification: str | None = None
    """The forge: what the check found when it did not pass."""

    verified: bool | None = None
    """The forge: whether `forgejo doctor` and `git fsck` passed; `null` until checked."""
