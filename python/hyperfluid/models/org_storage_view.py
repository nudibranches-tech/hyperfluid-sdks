# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .storage_check import StorageCheck


@dataclasses.dataclass(kw_only=True)
class OrgStorageView(BaseModel):
    """The `OrgStorageView` object."""

    default_per_bucket_quota_gb: int

    freeze_writes: bool

    name: str

    namespace: str

    ready: bool

    rgw_instances: int

    storage_quota_gb: int

    checks: list[StorageCheck] | None = None
    """The parts of the storage and whether each works; `ready` with a failing
    check is degraded storage."""

    organization_id: UUID | None = None

    s3_gateway_endpoint: str | None = None
    """External HTTPS S3 endpoint of the organization, the only path to its object storage. Absent
    until provisioned."""
