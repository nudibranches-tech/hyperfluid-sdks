# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .spread_level import SpreadLevel


@dataclasses.dataclass(kw_only=True)
class WorkloadSpreadView(BaseModel):
    """How the instances of a workload are spread over the machines of its
    placement (ADR-0070 D12), as the operator observed it. Never names a
    machine."""

    instances: int
    """Instances running on a machine."""

    machines: int
    """Distinct machines they run on."""

    share_machine: bool
    """Two instances or more share a machine: "both instances run on the
    same machine"."""

    waiting: int
    """Instances waiting for a machine of their own (the required level)."""

    level: SpreadLevel | None = None

    pending_level: SpreadLevel | None = None
