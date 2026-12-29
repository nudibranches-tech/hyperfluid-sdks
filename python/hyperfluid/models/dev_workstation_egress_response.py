# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .workload_egress import WorkloadEgress
    from .workload_egress_status import WorkloadEgressStatus


@dataclasses.dataclass(kw_only=True)
class DevWorkstationEgressResponse(BaseModel):
    """The egress lists attached to a workstation, and what is in force for them: mode, compliance and
    the status of each item. `status` is `null` until the lists are first applied."""

    egress: WorkloadEgress | None = None

    status: WorkloadEgressStatus | None = None
