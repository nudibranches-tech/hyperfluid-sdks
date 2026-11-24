# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class VolumeBackupActionLog(BaseModel):
    """Audit payload for a volume backup action that gives up data: a restore's hold released, or an
    app or workstation deleted without its final point. The actor is the enclosing request's
    `oauth_id`."""

    action: str
    """`release_restore_hold` or `skip_final_backup`."""

    harbor_id: UUID

    resource_kind: str
    """`VolumeRestore`, `ContainerApp` or `DevWorkstation`."""

    resource_name: str
