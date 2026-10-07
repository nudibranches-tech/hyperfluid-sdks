# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class Harbor(BaseModel):
    """A harbor is a collection of [DataDocks](super::datadock::Datadock)
    Each harbor belongs to an [Org](super::org::Org)
    Each harbor has an owner who is a [User](super::user::User)"""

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
