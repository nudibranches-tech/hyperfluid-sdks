# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class WorkerAutoScaling(BaseModel):
    """The `WorkerAutoScaling` object."""

    enabled: bool | None = None

    max_replicas: int | None = None

    min_replicas: int | None = None

    target_cpu_utilization: int | None = None

    target_memory_utilization: int | None | Unset = UNSET
