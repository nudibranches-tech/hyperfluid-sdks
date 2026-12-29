# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class PartitionInput(BaseModel):
    """A compute partition: a set of nodes and its Slurm partition."""

    name: str
    """Partition name (DNS-1123 label, unique within the dock)."""

    cpu: str | None = None
    """CPU per compute node (e.g. `"2"`)."""

    default: bool | None = None
    """Whether this is the cluster's default partition."""

    gpu: int | None | Unset = UNSET
    """GPUs per compute node. Omit for CPU-only partitions."""

    memory: str | None = None
    """Memory per compute node (e.g. `"4Gi"`)."""

    node_max: int | None = None
    """Maximum compute nodes (also the partition `MaxNodes` cap)."""

    node_min: int | None = None
    """Minimum running compute nodes (`0` = scale-to-zero)."""

    walltime_max: str | None | Unset = UNSET
    """Maximum wall-clock time for a job (Slurm `MaxTime`, e.g. `"04:00:00"`)."""


class _PartitionInputParamRequired(t.TypedDict):
    name: str
    """Partition name (DNS-1123 label, unique within the dock)."""


class PartitionInputParam(_PartitionInputParamRequired, total=False):
    """The JSON of :class:`PartitionInput` as a dict, keyed by its JSON names: methods take either."""

    cpu: str
    """CPU per compute node (e.g. `"2"`)."""

    default: bool
    """Whether this is the cluster's default partition."""

    gpu: int | None
    """GPUs per compute node. Omit for CPU-only partitions."""

    memory: str
    """Memory per compute node (e.g. `"4Gi"`)."""

    node_max: int
    """Maximum compute nodes (also the partition `MaxNodes` cap)."""

    node_min: int
    """Minimum running compute nodes (`0` = scale-to-zero)."""

    walltime_max: str | None
    """Maximum wall-clock time for a job (Slurm `MaxTime`, e.g. `"04:00:00"`)."""
