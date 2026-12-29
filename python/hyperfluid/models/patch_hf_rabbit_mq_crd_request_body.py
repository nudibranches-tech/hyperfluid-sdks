# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .rabbit_mq_plugin import RabbitMqPlugin, RabbitMqPluginLiteral
    from .resource_requirements_spec import (
        ResourceRequirementsSpec,
        ResourceRequirementsSpecParam,
    )
    from .workload_egress import WorkloadEgress, WorkloadEgressParam


@dataclasses.dataclass(kw_only=True)
class PatchHfRabbitMqCrdRequestBody(BaseModel):
    """The `PatchHfRabbitMqCrdRequestBody` object."""

    description: str | None | Unset = UNSET
    """Optional description."""

    egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET

    image: str | None | Unset = UNSET
    """RabbitMQ container image."""

    plugins: t.Sequence[RabbitMqPlugin | RabbitMqPluginLiteral] | None | Unset = UNSET
    """Plugins to enable, from the fixed allowlist. Replaces the current list."""

    replicas: int | None | Unset = UNSET
    """Number of broker nodes: 1, 3 or 5. Can only grow: a RabbitMQ cluster
    cannot be scaled down, and a lower value is rejected with a 400."""

    resources: (
        ResourceRequirementsSpec | ResourceRequirementsSpecParam | None | Unset
    ) = UNSET

    storage: str | None | Unset = UNSET
    """Volume size per node (e.g. "20Gi"). Can only grow: a smaller value is
    rejected with a 400."""

    tags: list[str] | None | Unset = UNSET
    """User-defined tags."""


class PatchHfRabbitMqCrdRequestBodyParam(t.TypedDict, total=False):
    """The JSON of :class:`PatchHfRabbitMqCrdRequestBody` as a dict, keyed by its JSON names: methods take either."""

    description: str | None
    """Optional description."""

    egress: WorkloadEgress | WorkloadEgressParam | None

    image: str | None
    """RabbitMQ container image."""

    plugins: t.Sequence[RabbitMqPlugin | RabbitMqPluginLiteral] | None
    """Plugins to enable, from the fixed allowlist. Replaces the current list."""

    replicas: int | None
    """Number of broker nodes: 1, 3 or 5. Can only grow: a RabbitMQ cluster
    cannot be scaled down, and a lower value is rejected with a 400."""

    resources: ResourceRequirementsSpec | ResourceRequirementsSpecParam | None

    storage: str | None
    """Volume size per node (e.g. "20Gi"). Can only grow: a smaller value is
    rejected with a 400."""

    tags: list[str] | None
    """User-defined tags."""
