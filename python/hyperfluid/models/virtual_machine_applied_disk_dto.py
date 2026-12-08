# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class VirtualMachineAppliedDiskDto(BaseModel):
    """A data disk the guest booted with."""

    serial: str

    volume_name: str
