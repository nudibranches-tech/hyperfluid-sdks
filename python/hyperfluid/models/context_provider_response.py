# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ContextProviderResponse(BaseModel):
    """Response for a context provider."""

    created_at: datetime

    enabled: bool

    id: UUID

    name: str

    organization_id: UUID

    provider_type: str

    sync_interval_seconds: int

    updated_at: datetime

    last_sync_at: datetime | None = None

    last_sync_error: str | None = None

    last_sync_status: str | None = None

    last_sync_user_count: int | None = None
