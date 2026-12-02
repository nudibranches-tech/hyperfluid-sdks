# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ArgocdSyncRequestedLog(BaseModel):
    """A member asked Argo CD to sync an application."""

    actor: UUID

    argo_instance: str

    harbor_id: UUID

    organization_id: UUID

    prune: bool

    resource_id: str
