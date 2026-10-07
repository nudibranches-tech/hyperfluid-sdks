# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .backup_origin import BackupOrigin


@dataclasses.dataclass(kw_only=True)
class ManagedPostgresqlBackupResponse(BaseModel):
    """The `ManagedPostgresqlBackupResponse` object."""

    created_at: datetime

    harbor_id: UUID

    id: UUID

    managed_postgresql_id: UUID

    method: str

    name: str

    organization_id: UUID

    origin: BackupOrigin

    phase: str

    slug: str

    updated_at: datetime

    backup_id: str | None = None

    backup_name: str | None = None

    cnpg_backup_name: str | None = None

    conditions: t.Any = None

    error: str | None = None

    scheduled_backup_name: str | None = None

    size_bytes: int | None = None

    started_at: datetime | None = None

    stopped_at: datetime | None = None

    target: str | None = None
