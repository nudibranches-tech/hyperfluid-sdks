# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .object_storage_usage_collected_log import ObjectStorageUsageCollectedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventObjectStorageUsageCollectedVariant(BaseModel):
    """The platform's usage sweep read the organization's buckets on one
    backend. One event per
    sweep per (organization, backend), reported by the platform through
    the internal API."""

    data: ObjectStorageUsageCollectedLog

    type: t.Literal["object_storage_usage_collected"] = "object_storage_usage_collected"
