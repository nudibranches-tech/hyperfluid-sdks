# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .kafka_consumer_group import KafkaConsumerGroup
    from .kafka_topic_info import KafkaTopicInfo


@dataclasses.dataclass(kw_only=True)
class KafkaMetadata(BaseModel):
    """Dynamic metadata about the Kafka cluster (stored as JSONB)"""

    cluster_id: str | None = None

    consumer_groups: list[KafkaConsumerGroup] | None = None

    topics: list[KafkaTopicInfo] | None = None
