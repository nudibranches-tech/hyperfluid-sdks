# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .install_media import InstallMedia
    from .virtual_machine_desktop_response import VirtualMachineDesktopResponse
    from .virtual_machine_disk_dto import VirtualMachineDiskDto
    from .virtual_machine_network_response import VirtualMachineNetworkResponse
    from .workload_placement_view import WorkloadPlacementView


@dataclasses.dataclass(kw_only=True)
class VirtualMachineResponse(BaseModel):
    """The `VirtualMachineResponse` object."""

    cpu: str

    created_at: datetime

    disk: str

    disks: list[VirtualMachineDiskDto]
    """The volumes attached as extra disks, in the order the operator reports
    them. Always present: a VM with no data disk has an empty list."""

    harbor_id: UUID

    id: UUID

    image_key: str

    image_source_ref: str

    memory: str

    name: str

    network: VirtualMachineNetworkResponse

    organization_id: UUID

    running: bool

    slug: str

    tags: list[str]

    updated_at: datetime

    capabilities: t.Any = None
    """Observed guest capabilities: which consoles are attached, whether the
    guest agent is connected, and the guest OS when it reports one. `None`
    until the operator has seen a `VirtualMachineInstance`."""

    conditions: t.Any = None

    description: str | None = None

    desktop: VirtualMachineDesktopResponse | None = None

    import_progress: int | None = None
    """Percentage of the root disk imported so far; present only while the
    import runs."""

    install_media: InstallMedia | None = None

    ip_address: str | None = None

    phase: str | None = None

    placement: WorkloadPlacementView | None = None

    port_forward: bool | None = None
    """Whether the owner turned port forwarding on for this VM
    (`spec.portForward`, ADR-0062), as the operator last reported it.
    Tunnels open only while the platform's rules allow them too. Absent
    (an older console) reads as off."""

    port_forward_allowed: bool | None = None
    """Whether the platform allows port forwarding for this VM's organization:
    the effective `virtual_machines_port_forward` security rule, which folds
    in the platform-wide `port_forward` rule and the availability. Off means
    a platform administrator must allow it before the owner's flag
    (`port_forward`) can take effect. Read-only, never accepted as input.
    An older console does not send it."""

    user_data_secret_name: str | None = None

    vmi_name: str | None = None

    volume_backup_enabled: bool | None = None
    """Whether the root disk is backed up (`spec.volumeBackup`). Set by the single-VM read only;
    `null` elsewhere or when the resource could not be read."""

    volume_backup_target: str | None = None
    """The backup target (its name) the root disk's points go to, `null` for the platform's."""
