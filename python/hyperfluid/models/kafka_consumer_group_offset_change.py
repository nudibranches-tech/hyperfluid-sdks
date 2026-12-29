# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class KafkaConsumerGroupOffsetChange(BaseModel):
    """The `KafkaConsumerGroupOffsetChange` object."""

    new_offset: int

    partition: int

    topic: str

    current: int | None = None
