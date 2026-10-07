# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class GpuFleetSummary(BaseModel):
    """Fleet-wide GPU aggregates — always visible to any authenticated org member
    (shared physical infra, ADR-0023 §5)."""

    allocated: int
    """GPUs currently claimed by scheduled workloads (Σ per-node `allocated`)."""

    free: int
    """GPUs free right now (Σ per-node `free`)."""

    node_count: int
    """Number of GPU nodes in the fleet."""

    product_models: list[str]
    """Distinct GPU product models present (e.g. "AMD_Radeon_AI_PRO_R9700"),
    sorted, deduplicated."""

    schedulable_count: int
    """Number of nodes currently schedulable (Ready & not cordoned/tainted)."""

    total: int
    """Total schedulable GPUs across the fleet (Σ per-node `allocatable`)."""
