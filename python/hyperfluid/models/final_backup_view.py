# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .backup_state import BackupState


@dataclasses.dataclass(kw_only=True)
class FinalBackupView(BaseModel):
    """A final backup as the Environments page shows it."""

    cluster_name: str

    key: str

    state: BackupState

    detail: str | None = None

    finished_at: datetime | None = None
