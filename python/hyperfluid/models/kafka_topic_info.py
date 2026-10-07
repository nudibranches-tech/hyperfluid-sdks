# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class KafkaTopicInfo(BaseModel):
    """The `KafkaTopicInfo` object."""

    name: str

    partitions: int

    replication_factor: int

    cleanup_policy: str | None = None

    retention_ms: int | None = None
