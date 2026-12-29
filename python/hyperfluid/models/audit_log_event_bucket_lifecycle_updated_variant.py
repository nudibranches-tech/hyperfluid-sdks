# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .bucket_lifecycle_updated_log import BucketLifecycleUpdatedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventBucketLifecycleUpdatedVariant(BaseModel):
    """A bucket's lifecycle rules were replaced or removed, through the console or the S3 endpoint.
    Rules can delete data, so every change is on the record."""

    data: BucketLifecycleUpdatedLog

    type: t.Literal["bucket_lifecycle_updated"] = "bucket_lifecycle_updated"
