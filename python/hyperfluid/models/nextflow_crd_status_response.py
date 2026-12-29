# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .workload_egress_status import WorkloadEgressStatus


@dataclasses.dataclass(kw_only=True)
class NextflowCrdStatusResponse(BaseModel):
    """Runtime state of a Nextflow environment: its granted buckets, its unresolved allowlists."""

    granted_buckets: list[str]

    phase: str
    """`Pending` | `Provisioning` | `Ready` | `Error` | `Unknown`."""

    spec_observed: bool
    """`status.observedGeneration == metadata.generation`. Without it a spec
    the platform has not looked at yet and one it has looked at and cannot
    satisfy render identically - mirrors `AirflowCrdStatusResponse`."""

    egress: WorkloadEgressStatus | None = None

    message: str | None = None

    runtime_image: str | None = None

    task_namespace: str | None = None

    work_volume_capacity: str | None = None
