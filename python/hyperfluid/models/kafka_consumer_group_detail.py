# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .kafka_consumer_group_member import KafkaConsumerGroupMember
    from .kafka_consumer_group_offset import KafkaConsumerGroupOffset


@dataclasses.dataclass(kw_only=True)
class KafkaConsumerGroupDetail(BaseModel):
    """The `KafkaConsumerGroupDetail` object."""

    group_id: str

    members: list[KafkaConsumerGroupMember]

    offsets: list[KafkaConsumerGroupOffset]

    protocol: str

    state: str
