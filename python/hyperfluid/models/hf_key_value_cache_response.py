# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class HfKeyValueCacheResponse(BaseModel):
    """The `HfKeyValueCacheResponse` object."""

    created_at: datetime

    harbor_id: UUID

    id: UUID

    image: str

    name: str

    organization_id: UUID

    slug: str

    tags: list[str]

    updated_at: datetime

    credentials_secret_name: str | None = None

    description: str | None = None

    host: str | None = None

    maxmemory: str | None = None

    maxmemory_policy: str | None = None

    message: str | None = None

    phase: str | None = None

    port: int | None = None
