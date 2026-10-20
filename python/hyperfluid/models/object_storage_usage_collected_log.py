# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ObjectStorageUsageCollectedLog(BaseModel):
    """Audit payload for one usage sweep over one organization's buckets on one
    backend. It names who read (the collector's principal), where (the
    backend and its driver), how much (buckets read, and those whose read
    failed) and when; never a bucket's content, key or credential."""

    backend: str
    """The `ObjectStorageBackend` (the zone id) the buckets live on."""

    buckets_failed: int
    """Buckets whose read failed (nothing recorded for them this sweep)."""

    buckets_read: int
    """Buckets whose usage was read and recorded."""

    driver: str
    """`cephRgw` or `s3`."""

    finished_at: datetime

    principal: str
    """Always [`OBJECT_STORAGE_USAGE_COLLECTOR_PRINCIPAL`]."""

    started_at: datetime
