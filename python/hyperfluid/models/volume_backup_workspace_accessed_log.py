# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class VolumeBackupWorkspaceAccessedLog(BaseModel):
    """Audit payload for a use of `volume_backup:manage_workspaces`. The actor is the enclosing
    request's `oauth_id`; the owners are the workstation owners whose points were reached."""

    action: str
    """`list`, `read` or `create`."""

    harbor_id: UUID

    owner_user_ids: list[UUID]

    workstations: list[str]
    """The workstations whose points were reached."""

    backups: list[str] | None = None
    """The restore points read or created, when the request named them."""
