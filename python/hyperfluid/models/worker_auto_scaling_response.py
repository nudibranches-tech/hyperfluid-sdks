# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class WorkerAutoScalingResponse(BaseModel):
    """The `WorkerAutoScalingResponse` object."""

    enabled: bool

    max_replicas: int

    min_replicas: int

    target_cpu_utilization: int

    target_memory_utilization: int | None = None
