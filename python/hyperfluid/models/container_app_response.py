# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .resource_origin import ResourceOrigin
    from .workload_placement_view import WorkloadPlacementView


@dataclasses.dataclass(kw_only=True)
class ContainerAppResponse(BaseModel):
    """The `ContainerAppResponse` object."""

    available_replicas: int

    created_at: datetime

    desired_replicas: int

    harbor_id: UUID

    id: UUID

    name: str

    organization_id: UUID

    ram_mib: int

    replicas: int

    slug: str

    storage_gib: int

    tags: list[str]

    updated_at: datetime

    updated_ready_replicas: int

    updated_replicas: int

    vcpu_millis: int

    conditions: t.Any = None

    description: str | None = None

    endpoint: str | None = None

    endpoints: list[str] | None = None
    """Every public URL this app answers on: the platform endpoint when it is still
    advertised, plus each custom domain that is serving. Empty when the app has no
    public route."""

    image: str | None = None
    """The image reference the app runs: `spec.image`, or the image its Git source resolved.
    Populated on list only. Absent when it could not be read, when a Git source has resolved
    nothing yet, and for an app that was just created."""

    phase: str | None = None

    placement: WorkloadPlacementView | None = None

    source: ResourceOrigin | None = None
