# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .forgejo_runner_status_response import ForgejoRunnerStatusResponse
    from .runner_flavor_dto import RunnerFlavorDto
    from .runner_resources_dto import RunnerResourcesDto
    from .workload_egress import WorkloadEgress


@dataclasses.dataclass(kw_only=True)
class ForgejoRunnerResponse(BaseModel):
    """A Forgejo runner, with its live status."""

    flavor: RunnerFlavorDto

    harbor_id: UUID
    """Owning harbor UUID (from `spec.harbor_id`)."""

    name: str
    """Name of the runner."""

    organization_id: UUID
    """Owning organization UUID (from `spec.organization_id`)."""

    replicas: int
    """Configured replica count (from `spec.replicas`)."""

    resources: RunnerResourcesDto

    status: ForgejoRunnerStatusResponse

    egress: WorkloadEgress | None = None

    generation: int | None = None
    """Generation of the runner's spec; compare it with `status.egress.observedGeneration` to
    detect a pending network change."""

    labels: list[str] | None = None
    """Runner registration labels (from `spec.labels`)."""

    registry_host: str | None = None
    """Platform OCI registry host CI jobs push to (from `spec.registry_host`)."""

    runner_image: str | None = None
    """Runner container image (from `spec.runner_image`)."""
