# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class Team(BaseModel):
    """An authz group, as a team."""

    id: UUID

    name: str
