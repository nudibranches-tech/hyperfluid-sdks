# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .airflow_crd_status_response import AirflowCrdStatusResponse
    from .airflow_egress_request import AirflowEgressRequest


@dataclasses.dataclass(kw_only=True)
class AirflowCrdSpecResponse(BaseModel):
    """The live `Airflow` CRD spec (source of truth in K8s), including fields the
    DB does not cache (`sleep_mode`, the raw `dag_source` reference, egress,
    config overrides, task quota) plus the operator-owned `status`."""

    sleep_mode: bool

    status: AirflowCrdStatusResponse

    triggerer_enabled: bool

    config: dict[str, str] | None = None
    """`airflow.cfg` overrides (`section.key` → value); `None` = none set."""

    cpu_limit: str | None = None

    cpu_request: str | None = None

    dag_bucket_ref: str | None = None
    """User-supplied bucket reference from `dag_source`, if any. `None` means
    either "not yet resolved" or "controller-provisioned" — the resolved
    name is available on the instance's `dag_bucket` (DB-cached status)."""

    egress: AirflowEgressRequest | None = None

    generation: int | None = None
    """The CR's `metadata.generation` this spec was read at. Send it back as
    `egress_generation` on an egress `PATCH` to have it refused with a
    `409` if the spec changed in between (C30)."""

    memory_limit: str | None = None

    memory_request: str | None = None

    postgres_ref: str | None = None

    runtime_image: str | None = None

    task_quota_max_pods: int | None = None
    """`count/pods` ceiling of the task namespace; `None` = platform default."""
