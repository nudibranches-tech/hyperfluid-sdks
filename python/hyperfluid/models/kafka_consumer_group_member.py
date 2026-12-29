# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .kafka_consumer_group_assignment import KafkaConsumerGroupAssignment


@dataclasses.dataclass(kw_only=True)
class KafkaConsumerGroupMember(BaseModel):
    """The `KafkaConsumerGroupMember` object."""

    assignments: list[KafkaConsumerGroupAssignment]

    client_id: str

    host: str

    member_id: str
