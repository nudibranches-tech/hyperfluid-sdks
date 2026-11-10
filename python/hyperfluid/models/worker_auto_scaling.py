# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class WorkerAutoScaling(BaseModel):
    """The `WorkerAutoScaling` object."""

    enabled: bool | None = None

    max_replicas: int | None = None

    min_replicas: int | None = None

    target_cpu_utilization: int | None = None

    target_memory_utilization: int | None = None


class WorkerAutoScalingParam(t.TypedDict, total=False):
    """The JSON of :class:`WorkerAutoScaling` as a dict, keyed by its JSON names: methods take either."""

    enabled: bool

    max_replicas: int

    min_replicas: int

    target_cpu_utilization: int

    target_memory_utilization: int | None
