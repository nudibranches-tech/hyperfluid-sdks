# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ManagedPostgresqlImportCreatedLog(BaseModel):
    """Audit payload for an import started into a managed PostgreSQL instance.
    The actor is the enclosing request's `oauth_id`.

    Identifies what was loaded and as whom; never the object's contents or a
    presigned URL."""

    bucket_name: str

    compression: str
    """`none` or `gzip`."""

    db_username: str
    """PostgreSQL role the import runs as."""

    format: str
    """`plain`, `custom` or `tar`."""

    import_id: UUID

    managed_postgresql_id: UUID

    object_key: str

    resource_id: str
    """`<harbor_slug>/<managed_postgresql_id>/<import_id>`, the import's HRN
    path, named `resource_id` so the audit-log API's existing
    `event->'data'->>'resource_id'` filter reaches this event."""

    size_bytes: int

    target_database: str
    """Database the import writes into."""
