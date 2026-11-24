# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .bucket_created_log import BucketCreatedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventBucketCreatedVariant(BaseModel):
    """A bucket was created through the console's REST door or s0's
    delegated `CreateBucket`, with the options it was created with
    (versioning, tag keys, lifecycle rule ids, Object Lock). Written once
    the creation succeeded; never for one rolled back."""

    data: BucketCreatedLog

    type: t.Literal["bucket_created"] = "bucket_created"
