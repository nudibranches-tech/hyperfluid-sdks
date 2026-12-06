# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RoleRef(BaseModel):
    """The role carrying an access."""

    id: UUID

    name: str | None = None
