# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RegistryResponse(BaseModel):
    """The environment's registry."""

    created_at: datetime

    harbor_id: UUID
    """Environment that owns this registry (one per environment)."""

    id: UUID

    is_ready: bool
    """`true` once the registry can be used."""

    name: str

    organization_id: UUID

    registry_base_domain: str

    slug: str

    updated_at: datetime

    external_endpoint: str | None = None
    """The registry host, `<org>.rg.<base-domain>`. Absent until ready."""
