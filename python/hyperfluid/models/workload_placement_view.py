# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .workload_placement_group_ref import WorkloadPlacementGroupRef
    from .workload_spread_view import WorkloadSpreadView


@dataclasses.dataclass(kw_only=True)
class WorkloadPlacementView(BaseModel):
    """The placement of a workload."""

    current: WorkloadPlacementGroupRef

    revoked: bool
    """The organization may no longer aim at the current group (its grant
    was revoked, D4). The workload keeps running and healing; a new
    workload cannot be placed there."""

    pending: WorkloadPlacementGroupRef | None = None

    spread: WorkloadSpreadView | None = None
