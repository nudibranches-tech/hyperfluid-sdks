# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ComputeDockPartitionStatus(BaseModel):
    """Live node counts for one partition."""

    name: str
    """Partition name, as in the compute dock's spec."""

    ready_nodes: int
    """Compute nodes currently `Ready`."""

    total_nodes: int
    """Desired replicas for this partition."""
