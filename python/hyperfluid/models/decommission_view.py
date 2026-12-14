# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .data_deletion_gate import DataDeletionGate
    from .final_backup_view import FinalBackupView
    from .place_resource_view import PlaceResourceView


@dataclasses.dataclass(kw_only=True)
class DecommissionView(BaseModel):
    """A Staging or Production place that stopped running, with what it left behind."""

    backups: list[FinalBackupView]

    confirm_text: str
    """What to type to confirm: `<product slug>/<environment>`."""

    decommissioned_at: datetime

    decommissioned_by: UUID

    deletion: DataDeletionGate

    detached: list[PlaceResourceView]
    """The databases, buckets and secrets it keeps, detached, until "Delete data"."""

    data_deleted_at: datetime | None = None

    data_deleted_by: UUID | None = None

    release_id: UUID | None = None
    """The release it ran when it stopped."""
