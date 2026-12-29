# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .kafka_broker_reachability import KafkaBrokerReachability
    from .kafka_live_topic import KafkaLiveTopic


@dataclasses.dataclass(kw_only=True)
class KafkaLiveTopicsPage(BaseModel):
    """The `KafkaLiveTopicsPage` object."""

    data: list[KafkaLiveTopic]

    limit: int

    page: int

    reachability: KafkaBrokerReachability

    total: int
