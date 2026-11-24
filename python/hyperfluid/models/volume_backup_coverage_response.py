# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .volume_backup_coverage_state import VolumeBackupCoverageState
    from .volume_backup_location_kind import VolumeBackupLocationKind
    from .volume_backup_source_kind import VolumeBackupSourceKind
    from .volume_backup_uncovered_reason import VolumeBackupUncoveredReason


@dataclasses.dataclass(kw_only=True)
class VolumeBackupCoverageResponse(BaseModel):
    """Backup state of one volume."""

    claim_name: str

    consecutive_failures: int
    """Scheduled runs that failed in a row."""

    in_flight: bool
    """A point of this volume is being taken."""

    point_count: int
    """Completed points of this volume name, deleted ones of earlier volumes included."""

    source_kind: VolumeBackupSourceKind

    source_name: str

    workspace: bool
    """A workstation's volume: only its owner sees it."""

    backup_target: str | None = None
    """The backup target's name while the points go to the one the app or workstation picked."""

    coverage: VolumeBackupCoverageState | None = None

    last_success_at: datetime | None = None

    location_kind: VolumeBackupLocationKind | None = None

    next_run_at: datetime | None = None

    uncovered_reason: VolumeBackupUncoveredReason | None = None
