# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ArgocdAutoSyncResumedLog(BaseModel):
    """A member resumed an application's auto-sync."""

    actor: UUID

    argo_instance: str

    harbor_id: UUID

    organization_id: UUID

    resource_id: str

    restore_original_revision: bool
