# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .virtual_machine_change_log import VirtualMachineChangeLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventVirtualMachineChangeVariant(BaseModel):
    """A principal changed a virtual machine's configuration through the
    console: staged a hardware or layout change, requested the restart that
    applies it, discarded it, or released the root disk (ADR-0079)."""

    data: VirtualMachineChangeLog

    type: t.Literal["virtual_machine_change"] = "virtual_machine_change"
