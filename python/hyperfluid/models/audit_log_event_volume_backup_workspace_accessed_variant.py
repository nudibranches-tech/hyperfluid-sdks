# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .volume_backup_workspace_accessed_log import VolumeBackupWorkspaceAccessedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventVolumeBackupWorkspaceAccessedVariant(BaseModel):
    """A principal reached the restore points of another user's workstation through
    `volume_backup:manage_workspaces` (ADR-0063 D11). Recorded on every such use."""

    data: VolumeBackupWorkspaceAccessedLog

    type: t.Literal["volume_backup_workspace_accessed"] = (
        "volume_backup_workspace_accessed"
    )
