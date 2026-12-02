# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ArgocdAutoSyncPausedLog(BaseModel):
    """A member paused an application's auto-sync."""

    actor: UUID

    argo_instance: str

    harbor_id: UUID

    organization_id: UUID

    reason: str

    resource_id: str
