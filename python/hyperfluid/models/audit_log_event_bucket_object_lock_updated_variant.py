# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .bucket_object_lock_updated_log import BucketObjectLockUpdatedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventBucketObjectLockUpdatedVariant(BaseModel):
    """A locked bucket's default retention was set, changed or cleared,
    through the console or s0's delegated `PutObjectLockConfiguration`."""

    data: BucketObjectLockUpdatedLog

    type: t.Literal["bucket_object_lock_updated"] = "bucket_object_lock_updated"
