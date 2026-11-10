# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class BackupTargetResponse(BaseModel):
    """The `BackupTargetResponse` object."""

    created_at: datetime

    destination_path: str

    endpoint_url: str

    harbor_id: UUID

    id: UUID

    insecure: bool

    name: str

    organization_id: UUID

    phase: str

    retention_days: int
    """Days of backups and WAL archives this target keeps before expiring them."""

    slug: str

    tags: list[str]

    updated_at: datetime

    access_key_secret_name: str | None = None

    conditions: t.Any = None

    description: str | None = None

    required_retention_days: int | None = None
    """Set only on the platform's external target: the retention its operating
    party must configure there (Object Lock). Required, not verified."""

    secret_access_key_secret_name: str | None = None
