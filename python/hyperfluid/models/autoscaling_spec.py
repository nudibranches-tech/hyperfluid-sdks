# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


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

    min_replicas: int | None | Unset = UNSET
    """Fewest replicas kept running. Absent means 1. `0` lets the app scale to
    zero when it receives no HTTP traffic: its routes then go through the
    KEDA HTTP interceptor, which holds the first request while a replica
    starts."""

    scale_to_zero_after_seconds: int | None | Unset = UNSET
    """Seconds without traffic before an app with `minReplicas: 0` is scaled to
    zero. Absent means KEDA's default, 300."""

    target_cpu_utilization: int | None | Unset = UNSET
    """Target average CPU use per replica, in percent of the vCPU sold to the
    app (`resources.entitlement.cpu`)."""

    target_http_concurrency: int | None | Unset = UNSET
    """Target concurrent HTTP requests per replica. Setting it routes the
    app's traffic through the KEDA HTTP interceptor, which counts them."""

    target_memory_utilization: int | None | Unset = UNSET
    """Target average memory use per replica, in percent of the memory sold to
    the app (`resources.requests.memory`)."""
