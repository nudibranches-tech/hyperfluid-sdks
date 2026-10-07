# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class KafkaConsumerGroup(BaseModel):
    """The `KafkaConsumerGroup` object."""

    group_id: str

    members: int

    state: str

    topics: list[str] | None = None
