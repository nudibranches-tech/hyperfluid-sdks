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


@dataclasses.dataclass(kw_only=True)
class ForgejoRunnerResponse(BaseModel):
    """Response DTO for a `ForgejoRunner` CR, including live status fields for
    polling in the UI."""

    allowlists: list[str]
    """Names of the egress allow-lists attached to this runner."""

    extra_egress_fqdns: list[str]
    """Extra egress FQDNs as stored on the CR, including the platform registry
    host the console injects at creation."""

    flavor: RunnerFlavorDto

    harbor_id: UUID
    """Owning harbor UUID (from `spec.harbor_id`)."""

    name: str
    """CR `metadata.name`."""

    organization_id: UUID
    """Owning organization UUID (from `spec.organization_id`)."""

    replicas: int
    """Configured replica count (from `spec.replicas`)."""

    resources: RunnerResourcesDto

    status: ForgejoRunnerStatusResponse

    generation: int | None = None
    """`metadata.generation` of the CR; compare with
    `status.egress_observed_generation` to detect a pending network change."""

    labels: list[str] | None = None
    """Runner registration labels (from `spec.labels`)."""

    registry_host: str | None = None
    """Platform OCI registry host CI jobs push to (from `spec.registry_host`)."""

    runner_image: str | None = None
    """Runner container image (from `spec.runner_image`)."""
