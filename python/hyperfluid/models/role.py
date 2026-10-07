# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class Role(BaseModel):
    """The `Role` object."""

    created_at: datetime

    id: UUID

    is_system: bool

    name: str

    organization_id: UUID

    updated_at: datetime

    color: str | None = None

    description: str | None = None
