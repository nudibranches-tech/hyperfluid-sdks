# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .worker_auto_scaling import WorkerAutoScaling, WorkerAutoScalingParam


@dataclasses.dataclass(kw_only=True)
class TrinoInternalConfig(BaseModel):
    """The `TrinoInternalConfig` object."""

    worker_replicas: int

    coordinator_cpu: str | None = None

    coordinator_memory: str | None = None

    hash_partition_count: int | None = None

    max_memory_per_node: str | None = None

    query_max_execution_time: str | None = None

    query_max_memory: str | None = None

    task_concurrency: int | None = None

    worker_auto_scaling: WorkerAutoScaling | None = None

    worker_cpu: str | None = None

    worker_memory: str | None = None


class _TrinoInternalConfigParamRequired(t.TypedDict):
    worker_replicas: int


class TrinoInternalConfigParam(_TrinoInternalConfigParamRequired, total=False):
    """The JSON of :class:`TrinoInternalConfig` as a dict, keyed by its JSON names: methods take either."""

    coordinator_cpu: str | None

    coordinator_memory: str | None

    hash_partition_count: int | None

    max_memory_per_node: str | None

    query_max_execution_time: str | None

    query_max_memory: str | None

    task_concurrency: int | None

    worker_auto_scaling: WorkerAutoScaling | WorkerAutoScalingParam | None

    worker_cpu: str | None

    worker_memory: str | None
