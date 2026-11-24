# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .virtual_machine_disk_state import VirtualMachineDiskState


@dataclasses.dataclass(kw_only=True)
class VirtualMachineDiskDto(BaseModel):
    """One volume attached to a virtual machine."""

    guest_path: str
    """Where the disk shows in the guest, `/dev/disk/by-id/virtio-<serial>`."""

    serial: str
    """The serial the attachment carries: the guest sees the disk under it."""

    state: VirtualMachineDiskState

    volume_name: str
    """Name of the volume, unique within the environment."""

    message: str | None = None

    reason: str | None = None
    """Why the attachment is in this state, when it has a reason."""

    volume_id: UUID | None = None
    """The volume's console id, once the operator has registered it."""
