# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .virtual_machine_usage_dto import VirtualMachineUsageDto


@dataclasses.dataclass(kw_only=True)
class VirtualMachinesUsageResponse(BaseModel):
    """Usage of every virtual machine of an environment over a range."""

    harbor_id: UUID

    range: str
    """Wire form of the range (`"24h"`, …)."""

    virtual_machines: list[VirtualMachineUsageDto]
    """One entry per VM that ran during the range, by name. A VM stopped all
    along, or whose metrics are not collected yet, is absent."""
