# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .bucket_transfer_log import BucketTransferLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventBucketObjectsMoveVariant(BaseModel):
    """As `BucketObjectsCopy`, the originals being deleted."""

    data: BucketTransferLog

    type: t.Literal["bucket_objects_move"] = "bucket_objects_move"
