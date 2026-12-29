# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .kafka_managed_topic_ref import KafkaManagedTopicRef
    from .kafka_topic_drift import KafkaTopicDrift


@dataclasses.dataclass(kw_only=True)
class KafkaLiveTopic(BaseModel):
    """The `KafkaLiveTopic` object."""

    drift: KafkaTopicDrift

    internal: bool

    name: str

    partitions: int

    replication_factor: int

    managed: KafkaManagedTopicRef | None = None

    size_bytes: int | None = None
