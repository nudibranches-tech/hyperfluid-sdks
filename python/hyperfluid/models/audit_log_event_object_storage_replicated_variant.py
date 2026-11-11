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
    backup target (ADR-0047 D6). Its identity reads every tenant's data, so
    each run is recorded per bucket, reported by the operator once the run
    ends; s0 records the reads themselves."""

    data: ObjectStorageReplicatedLog

    type: t.Literal["object_storage_replicated"] = "object_storage_replicated"
