# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ContextualRestrictionResponse(BaseModel):
    """Response for a contextual restriction."""

    created_at: datetime

    data_selector: t.Any

    enabled: bool

    id: UUID

    name: str

    organization_id: UUID

    priority: int

    updated_at: datetime

    user_requirement: t.Any

    data_dock_id: UUID | None = None

    description: str | None = None
