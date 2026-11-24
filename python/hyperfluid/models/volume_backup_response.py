# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .volume_backup_location_kind import VolumeBackupLocationKind
    from .volume_backup_point_origin import VolumeBackupPointOrigin
    from .volume_backup_point_phase import VolumeBackupPointPhase
    from .volume_backup_source_kind import VolumeBackupSourceKind


@dataclasses.dataclass(kw_only=True)
class VolumeBackupResponse(BaseModel):
    """One restore point."""

    claim_name: str
    """The volume (`PersistentVolumeClaim`) it was taken from. Points of a volume deleted and
    re-created under the same name share it."""

    in_flight: bool
    """The point is not finished yet."""

    name: str
    """The point's name, unique in its environment."""

    origin: VolumeBackupPointOrigin

    source_kind: VolumeBackupSourceKind

    source_name: str
    """The app or workstation, which may no longer exist."""

    workspace: bool
    """A workstation's point: only its owner sees it."""

    completed_at: datetime | None = None

    created_at: datetime | None = None

    error: str | None = None
    """Why a failed point failed, in plain words."""

    location_kind: VolumeBackupLocationKind | None = None

    locked_until: datetime | None = None
    """External points cannot be deleted before this time."""

    phase: VolumeBackupPointPhase | None = None

    restore_size_bytes: int | None = None
    """Size of the volume a restore needs."""

    size_bytes: int | None = None
    """Bytes the point holds."""

    snapshot_time: datetime | None = None
    """When the volume was captured."""
