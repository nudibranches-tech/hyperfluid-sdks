# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .virtual_machine_applied_disk_dto import VirtualMachineAppliedDiskDto
    from .virtual_machine_media_dto import VirtualMachineMediaDto


@dataclasses.dataclass(kw_only=True)
class VirtualMachineAppliedDto(BaseModel):
    """The configuration the guest booted with (ADR-0079 §C8), as the operator
    mirrors it in the CR's `status.applied`."""

    cpu: str

    disk: str

    disks: list[VirtualMachineAppliedDiskDto]

    media: list[VirtualMachineMediaDto]

    memory: str

    root_disk_released: bool

    boot_disk: str | None = None
    """The volume the guest booted from instead of its root disk."""

    boot_order: list[str] | None = None

    installer_attached: bool | None = None
    """Installer images only: whether the installation media is still
    attached to the running guest."""
