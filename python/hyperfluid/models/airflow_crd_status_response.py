# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .airflow_ui_permissions_response import AirflowUiPermissionsResponse
    from .dags_refresh_response import DagsRefreshResponse
    from .workload_egress_status import WorkloadEgressStatus


@dataclasses.dataclass(kw_only=True)
class AirflowCrdStatusResponse(BaseModel):
    """Runtime state of an Airflow environment: its task namespace, its network mode, its public host."""

    phase: str
    """`Pending` | `Provisioning` | `Running` | `Sleeping` | `Error` | `Unknown`."""

    spec_observed: bool
    """`status.observedGeneration == metadata.generation`."""

    dag_bucket: str | None = None

    dags_refresh: DagsRefreshResponse | None = None

    egress: WorkloadEgressStatus | None = None

    message: str | None = None

    network_mode: str | None = None
    """`ingress` or `httproute`."""

    public_host: str | None = None
    """Composed public hostname (`<label>.af.<base>`), identical in both
    network modes."""

    service_account: str | None = None

    task_namespace: str | None = None
    """Dedicated namespace the environment's task pods run in."""

    ui_permissions: AirflowUiPermissionsResponse | None = None

    web_url: str | None = None
    """Public https URL of the UI; absent until the route is actually serving."""
