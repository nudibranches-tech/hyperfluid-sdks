# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .airflow_ui_permissions_response import AirflowUiPermissionsResponse
    from .dags_refresh_response import DagsRefreshResponse
    from .external_egress_path_response import ExternalEgressPathResponse


@dataclasses.dataclass(kw_only=True)
class AirflowCrdStatusResponse(BaseModel):
    """Operator-owned runtime state read straight off the `Airflow` CR status —
    the fields the console DB does not cache (task namespace, network mode,
    public host) travel through here."""

    phase: str
    """`Pending` | `Provisioning` | `Running` | `Sleeping` | `Error` | `Unknown`."""

    spec_observed: bool
    """`status.observedGeneration == metadata.generation`. Without it a spec
    the operator has not looked at yet and one it has looked at and cannot
    satisfy render identically, and a `waitReady`-style poller cannot tell
    a pre-patch read of `phase`/`message` from a converged one — mirrors
    `AirflowConnectionResponse::spec_observed` for the same reason."""

    unresolved_allowlists: list[str]
    """Names from `egress.allowlists` the operator's last reconcile could not
    resolve to an `EgressAllowlist` of this Harbor. Empty is the healthy
    case; a name here reaches the task policy as nothing at all."""

    dag_bucket: str | None = None

    dags_refresh: DagsRefreshResponse | None = None

    external_egress: list[ExternalEgressPathResponse] | None = None
    """The network paths of the environment's custom egress hosts, as the
    operator last rendered them (`status.externalEgress`). Empty when there
    is none.

    Not `required` in the schema: a client generated from this spec must
    still decode the body of a console that predates the field. Absent
    means empty."""

    external_egress_current: bool | None = None
    """Whether `external_egress` was planned from the spec as it is now (C31):
    `false` only for an environment with host entries (in the spec or
    published) whose `status.externalEgressGeneration` is absent or differs
    from `metadata.generation`. While `false`, every spec entry reads
    pending, and a published entry the spec no longer carries may still be
    open (an operator that does not plan host entries, or has not yet).

    Not `required` in the schema, like `external_egress`; absent means
    current."""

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
