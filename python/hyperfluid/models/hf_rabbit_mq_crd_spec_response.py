# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .rabbit_mq_plugin import RabbitMqPlugin
    from .resource_requirements_spec import ResourceRequirementsSpec
    from .workload_egress import WorkloadEgress
    from .workload_egress_status import WorkloadEgressStatus


@dataclasses.dataclass(kw_only=True)
class HfRabbitMqCrdSpecResponse(BaseModel):
    """The `HfRabbitMqCrdSpecResponse` object."""

    plugins: list[RabbitMqPlugin]

    egress: WorkloadEgress | None = None

    egress_status: WorkloadEgressStatus | None = None

    image: str | None = None
    """The image the broker runs: the platform's image, or the pinned `spec.image` until the broker
    has started. Absent before that when no image is pinned."""

    ready_replicas: int | None = None
    """Nodes that are ready."""

    replicas: int | None = None
    """Pinned node count; absent when the broker tracks the platform default."""

    resources: ResourceRequirementsSpec | None = None

    storage: str | None = None
    """Pinned volume size; absent when the broker tracks the platform default."""
