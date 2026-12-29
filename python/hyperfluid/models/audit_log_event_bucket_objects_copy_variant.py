# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .bucket_transfer_log import BucketTransferLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventBucketObjectsCopyVariant(BaseModel):
    """A principal asked to copy selected objects of a bucket to another folder
    or bucket, or that copy ended. Counts, never a list of
    keys."""

    data: BucketTransferLog

    type: t.Literal["bucket_objects_copy"] = "bucket_objects_copy"
