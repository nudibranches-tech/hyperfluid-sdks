# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class KafkaLagTrigger(BaseModel):
    """Scales the app on the lag of a consumer group of a `KafkaHFService` of the harbor, read as one
    of its `application` clients."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "activation_lag_threshold": "activationLagThreshold",
        "consumer_group": "consumerGroup",
        "lag_threshold": "lagThreshold",
    }

    client: str
    """Name of the `KafkaHFClient` in the app's namespace. It must belong to
    `service` and have the `application` role."""

    consumer_group: str
    """Consumer group whose lag is measured."""

    lag_threshold: int
    """Messages of lag per replica above which the app scales out."""

    service: str
    """Name of the `KafkaHFService` in the app's namespace."""

    topic: str
    """Topic the group consumes. One literal topic name, no pattern."""

    activation_lag_threshold: int | None = None
    """Lag at which the app wakes from zero replicas. Absent: the autoscaler's default."""


class _KafkaLagTriggerParamRequired(t.TypedDict):
    client: str
    """Name of the `KafkaHFClient` in the app's namespace. It must belong to
    `service` and have the `application` role."""

    consumerGroup: str
    """Consumer group whose lag is measured."""

    lagThreshold: int
    """Messages of lag per replica above which the app scales out."""

    service: str
    """Name of the `KafkaHFService` in the app's namespace."""

    topic: str
    """Topic the group consumes. One literal topic name, no pattern."""


class KafkaLagTriggerParam(_KafkaLagTriggerParamRequired, total=False):
    """The JSON of :class:`KafkaLagTrigger` as a dict, keyed by its JSON names: methods take either."""

    activationLagThreshold: int | None
    """Lag at which the app wakes from zero replicas. Absent: the autoscaler's default."""
