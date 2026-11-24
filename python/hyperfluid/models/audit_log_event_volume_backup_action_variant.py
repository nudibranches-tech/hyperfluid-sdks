# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .volume_backup_action_log import VolumeBackupActionLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventVolumeBackupActionVariant(BaseModel):
    """A principal released a restore's hold on a volume ("start with an empty volume") or
    deleted an app or workstation without its final restore point (ADR-0063 D9, D11)."""

    data: VolumeBackupActionLog

    type: t.Literal["volume_backup_action"] = "volume_backup_action"
