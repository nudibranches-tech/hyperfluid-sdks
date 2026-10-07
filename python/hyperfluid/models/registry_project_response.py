# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RegistryProjectResponse(BaseModel):
    """The `RegistryProjectResponse` object."""

    created_at: datetime

    id: UUID

    name: str

    registry_id: UUID

    updated_at: datetime

    description: str | None = None
