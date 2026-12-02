# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ArgocdRevisionChangedLog(BaseModel):
    """A member changed the revision an application tracks."""

    actor: UUID

    argo_instance: str

    from_revision: str

    harbor_id: UUID

    organization_id: UUID

    resource_id: str

    to_revision: str
