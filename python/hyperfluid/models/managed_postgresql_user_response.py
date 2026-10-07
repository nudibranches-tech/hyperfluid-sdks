# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ManagedPostgresqlUserResponse(BaseModel):
    """The `ManagedPostgresqlUserResponse` object."""

    created_at: datetime

    id: UUID

    managed_postgresql_id: UUID

    organization_id: UUID

    permission_level: str

    slug: str

    tags: list[str]

    updated_at: datetime

    username: str

    conditions: t.Any = None

    description: str | None = None

    observed_permission_level: str | None = None

    phase: str | None = None
