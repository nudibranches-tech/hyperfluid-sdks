# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .kafka_broker_node import KafkaBrokerNode
    from .kafka_broker_reachability import KafkaBrokerReachability


@dataclasses.dataclass(kw_only=True)
class KafkaBrokerOverview(BaseModel):
    """The `KafkaBrokerOverview` object."""

    brokers: list[KafkaBrokerNode]

    partition_count: int

    reachability: KafkaBrokerReachability

    topic_count: int
    """From the broker, or from the console's records when it cannot be reached."""

    cluster_id: str | None = None

    controller_id: int | None = None
