# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .kafka_consumer_group_summary import KafkaConsumerGroupSummary
    from .kafka_groups_reachability import KafkaGroupsReachability


@dataclasses.dataclass(kw_only=True)
class KafkaConsumerGroupsPage(BaseModel):
    """The `KafkaConsumerGroupsPage` object."""

    data: list[KafkaConsumerGroupSummary]

    limit: int

    page: int

    reachability: KafkaGroupsReachability

    total: int
