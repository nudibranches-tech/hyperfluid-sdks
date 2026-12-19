# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CreateApiKeyResponse(BaseModel):
    """The `CreateApiKeyResponse` object."""

    created_at: datetime

    id: UUID

    key: str

    key_prefix: str

    name: str

    scopes: list[str]

    data_tags: list[str] | None = None
    """The data tags bound to the key (ADR-0098)."""

    expires_at: datetime | None = None
