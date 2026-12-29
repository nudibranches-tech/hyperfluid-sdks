# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .kafka_consumer_group_offset_change import KafkaConsumerGroupOffsetChange


@dataclasses.dataclass(kw_only=True)
class ResetKafkaConsumerGroupOffsetsResponse(BaseModel):
    """The `ResetKafkaConsumerGroupOffsetsResponse` object."""

    dry_run: bool

    offsets: list[KafkaConsumerGroupOffsetChange]
