# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class NextflowCrdStatusResponse(BaseModel):
    """Operator-owned runtime state read straight off the `Nextflow` CR status -
    the fields the console DB does not cache (granted buckets, unresolved
    allowlists) travel through here."""

    granted_buckets: list[str]

    phase: str
    """`Pending` | `Provisioning` | `Ready` | `Error` | `Unknown`."""

    spec_observed: bool
    """`status.observedGeneration == metadata.generation`. Without it a spec
    the operator has not looked at yet and one it has looked at and cannot
    satisfy render identically - mirrors `AirflowCrdStatusResponse`."""

    unresolved_allowlists: list[str]

    message: str | None = None

    runtime_image: str | None = None

    task_namespace: str | None = None

    work_volume_capacity: str | None = None
