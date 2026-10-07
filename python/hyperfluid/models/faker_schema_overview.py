# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class FakerSchemaOverview(BaseModel):
    """The `FakerSchemaOverview` object."""

    created_at: datetime

    data_container_id: UUID

    id: UUID

    name: str

    updated_at: datetime
