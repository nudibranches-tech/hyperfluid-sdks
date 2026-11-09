# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .backup_target_source_request import (
        BackupTargetSourceRequest,
        BackupTargetSourceRequestParam,
    )


@dataclasses.dataclass(kw_only=True)
class CreateBackupTargetCrdRequestBody(BaseModel):
    """The `CreateBackupTargetCrdRequestBody` object."""

    name: str
    """Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end with a hyphen."""

    source: BackupTargetSourceRequest | BackupTargetSourceRequestParam

    description: str | None | Unset = UNSET
    """Optional description (DB-only, not stored in CRD)"""

    insecure: bool | None = None
    """Skip TLS certificate verification when probing the S3 endpoint.
    Intended for development (self-signed certs). Defaults to false.
    Ignored for `internal` source, which is reached through the bucket's
    own in-cluster storage gateway."""

    retention_days: int | None | Unset = UNSET
    """Days of backups and WAL archives to keep before expiring them, 1..=35.
    Omitted means the platform default (7 days)."""

    tags: list[str] | None = None
    """User-defined tags (DB-only, not stored in CRD)"""


class _CreateBackupTargetCrdRequestBodyParamRequired(t.TypedDict):
    name: str
    """Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end with a hyphen."""

    source: BackupTargetSourceRequest | BackupTargetSourceRequestParam


class CreateBackupTargetCrdRequestBodyParam(
    _CreateBackupTargetCrdRequestBodyParamRequired, total=False
):
    """The JSON of :class:`CreateBackupTargetCrdRequestBody` as a dict, keyed by its JSON names: methods take either."""

    description: str | None
    """Optional description (DB-only, not stored in CRD)"""

    insecure: bool
    """Skip TLS certificate verification when probing the S3 endpoint.
    Intended for development (self-signed certs). Defaults to false.
    Ignored for `internal` source, which is reached through the bucket's
    own in-cluster storage gateway."""

    retention_days: int | None
    """Days of backups and WAL archives to keep before expiring them, 1..=35.
    Omitted means the platform default (7 days)."""

    tags: list[str]
    """User-defined tags (DB-only, not stored in CRD)"""
