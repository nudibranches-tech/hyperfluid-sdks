# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .worker_auto_scaling_response import WorkerAutoScalingResponse


@dataclasses.dataclass(kw_only=True)
class TrinoInternalConfigResponse(BaseModel):
    """The `TrinoInternalConfigResponse` object."""

    worker_replicas: int

    coordinator_cpu: str | None = None

    coordinator_memory: str | None = None

    hash_partition_count: int | None = None

    max_memory_per_node: str | None = None

    query_max_execution_time: str | None = None

    query_max_memory: str | None = None

    task_concurrency: int | None = None

    worker_auto_scaling: WorkerAutoScalingResponse | None = None

    worker_cpu: str | None = None

    worker_memory: str | None = None
