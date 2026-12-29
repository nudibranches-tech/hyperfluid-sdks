# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class EgressEnvironmentListChangedLog(BaseModel):
    """An environment's egress list changed: it follows its organization, or keeps
    its own list of `entries` entries."""

    entries: int

    follows_organization: bool

    harbor_id: UUID
