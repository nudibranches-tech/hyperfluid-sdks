# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .virtual_machine_change_action import VirtualMachineChangeAction


@dataclasses.dataclass(kw_only=True)
class VirtualMachineChangeLog(BaseModel):
    """A change of a VM's configuration made through the console."""

    action: VirtualMachineChangeAction

    actor: str
    """`<kind>:<console id>`, as `VolumeLifecycleLog.actor`."""

    harbor_id: UUID

    organization_id: UUID

    virtual_machine_id: UUID

    virtual_machine_name: str

    after: t.Any = None

    before: t.Any = None
    """The changed fields before the write (`{cpu, memory, disk}`, `{media, bootOrder, bootDisk}`,
    `{clipboard, fileTransfer}` with `null` for a flag that was absent)."""

    volume_name: str | None = None
    """The adopting volume of `root_disk_released`."""
