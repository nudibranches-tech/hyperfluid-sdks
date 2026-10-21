# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .instance_usage_dto import InstanceUsageDto
    from .metric_point_dto import MetricPointDto


@dataclasses.dataclass(kw_only=True)
class ContainerAppUsageDto(BaseModel):
    """The `ContainerAppUsageDto` object."""

    app_id: UUID

    cpu_allocation_millicores: int
    """The vCPU sold per instance, in millicores: what a CPU percentage is
    read against. The instance may burst a little above it."""

    cpu_millicores: list[MetricPointDto]
    """CPU in use, in millicores, summed over the app's instances. Every
    container of an instance counts, sidecars included, as on the app's
    own metrics panels."""

    instances: list[InstanceUsageDto]
    """Instances running at the end of the range, with their latest figures."""

    memory_limit_mib: int
    """The memory limit of each instance, in MiB. An instance that reaches it
    is killed and restarted."""

    memory_mib: list[MetricPointDto]
    """Memory working set, in MiB, summed over the app's instances (every
    container, sidecars included). Read against `memory_limit_mib`, the
    app container's own limit, it slightly overstates how close the app
    is to being killed when it runs a sidecar."""

    restarts: int
    """Container restarts over the range, replaced instances included."""
