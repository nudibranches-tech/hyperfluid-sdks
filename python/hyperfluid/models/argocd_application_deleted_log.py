# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ArgocdApplicationDeletedLog(BaseModel):
    """A member deleted an application."""

    actor: UUID

    argo_instance: str

    cascade: bool

    harbor_id: UUID

    organization_id: UUID

    resource_id: str
