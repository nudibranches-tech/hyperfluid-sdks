# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .managed_postgresql_import_compression import (
        ManagedPostgresqlImportCompression,
    )
    from .managed_postgresql_import_format import ManagedPostgresqlImportFormat
    from .managed_postgresql_import_phase import ManagedPostgresqlImportPhase


@dataclasses.dataclass(kw_only=True)
class ManagedPostgresqlImportResponse(BaseModel):
    """The `ManagedPostgresqlImportResponse` object."""

    bucket_name: str

    compression: ManagedPostgresqlImportCompression

    created_at: datetime

    db_username: str

    file_name: str

    format: ManagedPostgresqlImportFormat

    harbor_id: UUID

    id: UUID

    managed_postgresql_id: UUID

    name: str

    object_key: str

    organization_id: UUID

    phase: ManagedPostgresqlImportPhase

    size_bytes: int

    slug: str

    updated_at: datetime

    conditions: t.Any = None

    error: str | None = None

    error_code: str | None = None
    """Stable machine-readable failure code, for clients to translate."""

    etag: str | None = None

    managed_postgresql_user_id: UUID | None = None
    """The `ManagedPostgreSQLUser` the import runs as; null once that user
    has been deleted (`db_username` still names the role)."""

    source_deleted_at: datetime | None = None
    """When the staged object was removed from the bucket."""

    started_at: datetime | None = None

    stopped_at: datetime | None = None
