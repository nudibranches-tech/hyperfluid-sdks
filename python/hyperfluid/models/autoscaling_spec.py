# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .kafka_lag_trigger import KafkaLagTrigger, KafkaLagTriggerParam


@dataclasses.dataclass(kw_only=True)
class AutoscalingSpec(BaseModel):
    """Horizontal autoscaling of a container app."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "max_replicas": "maxReplicas",
        "min_replicas": "minReplicas",
        "scale_to_zero_after_seconds": "scaleToZeroAfterSeconds",
        "target_cpu_utilization": "targetCpuUtilization",
        "target_http_concurrency": "targetHttpConcurrency",
        "target_memory_utilization": "targetMemoryUtilization",
    }

    max_replicas: int
    """Most replicas the autoscaler may run. The quota reserves this many."""

    kafka: KafkaLagTrigger | None = None

    min_replicas: int | None = None
    """Fewest replicas kept running. Absent means 1. `0` lets the app scale to zero when it
    receives no HTTP traffic: the first request is then held while a replica starts."""

    scale_to_zero_after_seconds: int | None = None
    """Seconds without traffic before an app with `minReplicas: 0` is scaled to zero. Absent means
    300."""

    target_cpu_utilization: int | None = None
    """Target average CPU use per replica, in percent of the vCPU sold to the
    app (`resources.entitlement.cpu`)."""

    target_http_concurrency: int | None = None
    """Target concurrent HTTP requests per replica."""

    target_memory_utilization: int | None = None
    """Target average memory use per replica, in percent of the memory sold to
    the app (`resources.requests.memory`)."""


class _AutoscalingSpecParamRequired(t.TypedDict):
    maxReplicas: int
    """Most replicas the autoscaler may run. The quota reserves this many."""


class AutoscalingSpecParam(_AutoscalingSpecParamRequired, total=False):
    """The JSON of :class:`AutoscalingSpec` as a dict, keyed by its JSON names: methods take either."""

    kafka: KafkaLagTrigger | KafkaLagTriggerParam | None

    minReplicas: int | None
    """Fewest replicas kept running. Absent means 1. `0` lets the app scale to zero when it
    receives no HTTP traffic: the first request is then held while a replica starts."""

    scaleToZeroAfterSeconds: int | None
    """Seconds without traffic before an app with `minReplicas: 0` is scaled to zero. Absent means
    300."""

    targetCpuUtilization: int | None
    """Target average CPU use per replica, in percent of the vCPU sold to the
    app (`resources.entitlement.cpu`)."""

    targetHttpConcurrency: int | None
    """Target concurrent HTTP requests per replica."""

    targetMemoryUtilization: int | None
    """Target average memory use per replica, in percent of the memory sold to
    the app (`resources.requests.memory`)."""
