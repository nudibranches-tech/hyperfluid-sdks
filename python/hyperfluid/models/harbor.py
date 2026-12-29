# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class Harbor(BaseModel):
    """An environment: it groups data docks, belongs to an organization and has an owner."""

    id: UUID

    name: str

    namespace: str
    """The Kubernetes namespace the harbor's workloads are placed in
    (`hf-{org}-{harbor}`, hash-truncated to 63 chars). The console derives
    it once when it inserts the row and stores it in `harbors.namespace`;
    every reader uses the stored value."""

    organization_id: UUID

    slug: str

    owner_id: UUID | None = None
