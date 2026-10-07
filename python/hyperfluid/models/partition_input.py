# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class PartitionInput(BaseModel):
    """A compute partition (one Slinky NodeSet + Slurm partition)."""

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
