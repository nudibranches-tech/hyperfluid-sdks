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
    """The live configuration of an Airflow environment, with its runtime `status`."""

    sleep_mode: bool

    status: AirflowCrdStatusResponse

    triggerer_enabled: bool

    config: dict[str, str] | None = None
    """`airflow.cfg` overrides (`section.key` → value); absent = none set."""

    cpu_limit: str | None = None

    cpu_request: str | None = None

    dag_bucket_ref: str | None = None
    """User-supplied bucket reference from `dag_source`, if any. Absent when the platform created
    the bucket itself, or has not resolved it yet: the resolved name is in the instance's
    `dag_bucket`."""

    egress: AirflowEgressRequest | None = None

    generation: int | None = None
    """Generation of the spec this response was read at. Send it back as `egress_generation` on an
    egress `PATCH` to have it refused with a `409` if the spec changed in between."""

    memory_limit: str | None = None

    memory_request: str | None = None

    postgres_ref: str | None = None

    runtime_image: str | None = None

    task_quota_max_pods: int | None = None
    """`count/pods` ceiling of the task namespace; absent = platform default."""
