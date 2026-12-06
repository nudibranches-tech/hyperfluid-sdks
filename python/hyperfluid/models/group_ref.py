# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class GroupRef(BaseModel):
    """The group an access is held through."""

    id: UUID

    name: str | None = None
