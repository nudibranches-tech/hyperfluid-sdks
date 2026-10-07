# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ComputeDockPartitionStatus(BaseModel):
    """Live node counts for one partition, mirrored from the CRD status by the
    operator. Deliberately typed rather than passed through as raw JSON: this is
    the only per-partition readiness signal the console and `hfctl` have."""

    name: str
    """Partition name, matching the dock's CRD spec."""

    ready_nodes: int
    """Compute nodes currently `Ready`.

    The alias is load-bearing: the operator serialises the CRD's
    `PartitionStatus` into the jsonb column, and that type is camelCase. No
    `serde(default)` on purpose — a shape this can no longer read must
    surface as "no counts yet", never as a confident `0`."""

    total_nodes: int
    """Desired replicas for this partition."""
