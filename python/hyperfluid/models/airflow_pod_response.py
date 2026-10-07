# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AirflowPodResponse(BaseModel):
    """One pod of an Airflow environment — a platform component in the Harbor
    namespace, or a KubernetesExecutor task pod in the environment's task
    namespace."""

    component: str
    """`api-server` | `scheduler` | `dag-processor` | `triggerer` |
    `db-migrate` | `task`."""

    name: str

    namespace: str
    """Namespace the pod runs in (components: the Harbor workload namespace;
    tasks: the environment's task namespace)."""

    phase: str
    """Pod phase, or `Terminating` while a deletion is pending."""

    ready: bool

    restarts: int

    started_at: str | None = None

    status_detail: str | None = None
    """Why a non-ready pod is unhealthy — `"<reason>: <message>"` (e.g.
    `CrashLoopBackOff: back-off 5m0s restarting failed container…`). `None`
    when ready."""
