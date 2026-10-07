# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .backup_target_source_request import BackupTargetSourceRequest


@dataclasses.dataclass(kw_only=True)
class CreateBackupTargetCrdRequestBody(BaseModel):
    """The `CreateBackupTargetCrdRequestBody` object."""

    name: str
    """Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end with a hyphen."""

    source: BackupTargetSourceRequest

    description: str | None | Unset = UNSET
    """Optional description (DB-only, not stored in CRD)"""

    insecure: bool | None = None
    """Skip TLS certificate verification when probing the S3 endpoint.
    Intended for development (self-signed certs). Defaults to false.
    Ignored for `internal` source — credentials resolved from OrgStorage
    go to a cluster-local plaintext RGW endpoint."""

    retention_days: int | None | Unset = UNSET
    """Days of backups and WAL archives to keep before expiring them, 1..=35.
    Omitted means the platform default (7 days)."""

    tags: list[str] | None = None
    """User-defined tags (DB-only, not stored in CRD)"""
