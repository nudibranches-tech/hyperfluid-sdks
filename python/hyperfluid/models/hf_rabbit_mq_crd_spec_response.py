# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .rabbit_mq_plugin import RabbitMqPlugin
    from .resource_requirements_spec import ResourceRequirementsSpec


@dataclasses.dataclass(kw_only=True)
class HfRabbitMqCrdSpecResponse(BaseModel):
    """The `HfRabbitMqCrdSpecResponse` object."""

    plugins: list[RabbitMqPlugin]

    image: str | None = None
    """The image the broker runs: the operator's resolved image once it has
    reconciled, otherwise the pinned `spec.image`. Absent only before the
    first reconcile of a broker that pins none."""

    ready_replicas: int | None = None
    """Nodes that are ready, from the CR status."""

    replicas: int | None = None
    """Pinned node count; absent when the broker tracks the platform default."""

    resources: ResourceRequirementsSpec | None = None

    storage: str | None = None
    """Pinned volume size; absent when the broker tracks the platform default."""
