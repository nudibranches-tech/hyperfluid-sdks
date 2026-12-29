# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .object_storage_replicated_log import ObjectStorageReplicatedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventObjectStorageReplicatedVariant(BaseModel):
    """The Replication Manager read one bucket and copied it to the platform
    backup target."""

    data: ObjectStorageReplicatedLog

    type: t.Literal["object_storage_replicated"] = "object_storage_replicated"
