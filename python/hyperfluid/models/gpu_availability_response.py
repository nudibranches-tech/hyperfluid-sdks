# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class GpuAvailabilityResponse(BaseModel):
    """What the deploy surface needs to decide whether to offer the form at all,
    and how big a GPU count it may offer (#3710)."""

    budget: int
    """Effective `max_gpus` for the org; `-1` = unlimited."""

    budget_remaining: int
    """`budget - held`, floored at 0; `-1` when unlimited."""

    entitled: bool
    """`model_serving_enabled` for this org (deployment flag AND entitlement).
    `false` → the surface explains custom models are not enabled here."""

    fleet_allocatable: int
    """Allocatable GPUs across the whole fleet, cordoned nodes included."""

    fleet_free: int
    """Free GPUs on SCHEDULABLE cluster nodes."""

    fleet_schedulable_allocatable: int
    """Allocatable GPUs on schedulable nodes — the denominator behind
    "0 of 4 available"."""

    held: int
    """GPUs the org currently holds across every workload kind."""

    max_grantable: int
    """The largest GPU count that could be satisfied right now:
    `min(budget_remaining, fleet_free)`. The dialog must never offer more."""
