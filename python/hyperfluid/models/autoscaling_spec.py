# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AutoscalingSpec(BaseModel):
    """Horizontal autoscaling of a ContainerApp, reconciled into a KEDA
    `ScaledObject`.

    Every target is optional and resolved by the operator, never written here:
    an app that names no metric scales on CPU at
    `DEFAULT_TARGET_CPU_UTILIZATION`, and `minReplicas: 0` without an HTTP
    target scales on `DEFAULT_TARGET_HTTP_CONCURRENCY`."""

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

    min_replicas: int | None = None
    """Fewest replicas kept running. Absent means 1. `0` lets the app scale to
    zero when it receives no HTTP traffic: its routes then go through the
    KEDA HTTP interceptor, which holds the first request while a replica
    starts."""

    scale_to_zero_after_seconds: int | None = None
    """Seconds without traffic before an app with `minReplicas: 0` is scaled to
    zero. Absent means KEDA's default, 300."""

    target_cpu_utilization: int | None = None
    """Target average CPU use per replica, in percent of the vCPU sold to the
    app (`resources.entitlement.cpu`)."""

    target_http_concurrency: int | None = None
    """Target concurrent HTTP requests per replica. Setting it routes the
    app's traffic through the KEDA HTTP interceptor, which counts them."""

    target_memory_utilization: int | None = None
    """Target average memory use per replica, in percent of the memory sold to
    the app (`resources.requests.memory`)."""


class _AutoscalingSpecParamRequired(t.TypedDict):
    maxReplicas: int
    """Most replicas the autoscaler may run. The quota reserves this many."""


class AutoscalingSpecParam(_AutoscalingSpecParamRequired, total=False):
    """The JSON of :class:`AutoscalingSpec` as a dict, keyed by its JSON names: methods take either."""

    minReplicas: int | None
    """Fewest replicas kept running. Absent means 1. `0` lets the app scale to
    zero when it receives no HTTP traffic: its routes then go through the
    KEDA HTTP interceptor, which holds the first request while a replica
    starts."""

    scaleToZeroAfterSeconds: int | None
    """Seconds without traffic before an app with `minReplicas: 0` is scaled to
    zero. Absent means KEDA's default, 300."""

    targetCpuUtilization: int | None
    """Target average CPU use per replica, in percent of the vCPU sold to the
    app (`resources.entitlement.cpu`)."""

    targetHttpConcurrency: int | None
    """Target concurrent HTTP requests per replica. Setting it routes the
    app's traffic through the KEDA HTTP interceptor, which counts them."""

    targetMemoryUtilization: int | None
    """Target average memory use per replica, in percent of the memory sold to
    the app (`resources.requests.memory`)."""
