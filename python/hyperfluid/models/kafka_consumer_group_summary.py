# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class KafkaConsumerGroupSummary(BaseModel):
    """The `KafkaConsumerGroupSummary` object."""

    group_id: str

    members: int

    state: str

    topics: list[str]
    """The topics the members are assigned."""

    total_lag: int | None = None
    """The sum of the lag of the partitions the group has committed, over the topics it is
    assigned or has committed on. Absent when it has committed none."""
