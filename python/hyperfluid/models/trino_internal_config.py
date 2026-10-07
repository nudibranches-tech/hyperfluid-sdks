# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .worker_auto_scaling import WorkerAutoScaling


@dataclasses.dataclass(kw_only=True)
class TrinoInternalConfig(BaseModel):
    """The `TrinoInternalConfig` object."""

    worker_replicas: int

    coordinator_cpu: str | None | Unset = UNSET

    coordinator_memory: str | None | Unset = UNSET

    hash_partition_count: int | None | Unset = UNSET

    max_memory_per_node: str | None | Unset = UNSET

    query_max_execution_time: str | None | Unset = UNSET

    query_max_memory: str | None | Unset = UNSET

    task_concurrency: int | None | Unset = UNSET

    worker_auto_scaling: WorkerAutoScaling | None | Unset = UNSET

    worker_cpu: str | None | Unset = UNSET

    worker_memory: str | None | Unset = UNSET
