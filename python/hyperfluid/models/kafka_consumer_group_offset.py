# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class KafkaConsumerGroupOffset(BaseModel):
    """The `KafkaConsumerGroupOffset` object."""

    end_offset: int

    partition: int

    topic: str

    committed_offset: int | None = None

    lag: int | None = None
    """`end_offset - committed_offset`, never negative; absent without a commit."""
