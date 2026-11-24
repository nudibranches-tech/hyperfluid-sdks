# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .metric_point_dto import MetricPointDto


@dataclasses.dataclass(kw_only=True)
class VirtualMachineUsageDto(BaseModel):
    """The `VirtualMachineUsageDto` object."""

    cpu_millicores: list[MetricPointDto]
    """CPU in use by the guest, in millicores (1000 = one vCPU busy)."""

    memory_mib: list[MetricPointDto]
    """Memory the host holds for the guest (its QEMU working set), in MiB:
    the guest memory it has touched, which only grows towards the VM's
    memory until the VM restarts."""

    name: str
    """The VM's name, as the VM list shows it."""
