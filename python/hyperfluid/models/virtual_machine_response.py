# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .install_media import InstallMedia
    from .virtual_machine_applied_dto import VirtualMachineAppliedDto
    from .virtual_machine_desktop_response import VirtualMachineDesktopResponse
    from .virtual_machine_disk_dto import VirtualMachineDiskDto
    from .virtual_machine_media_dto import VirtualMachineMediaDto
    from .virtual_machine_network_response import VirtualMachineNetworkResponse
    from .workload_egress import WorkloadEgress
    from .workload_egress_status import WorkloadEgressStatus
    from .workload_placement_view import WorkloadPlacementView


@dataclasses.dataclass(kw_only=True)
class VirtualMachineResponse(BaseModel):
    """The `VirtualMachineResponse` object."""

    cpu: str

    created_at: datetime

    disk: str

    disks: list[VirtualMachineDiskDto]
    """The volumes attached as extra disks, in the order the platform reports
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

    applied: VirtualMachineAppliedDto | None = None

    boot_disk: str | None = None
    """The volume the virtual machine asks to boot from instead of its root disk (`spec.bootDisk`),
    applied at the next restart. Set by the single-VM read only; absent means the root disk."""

    boot_order: list[str] | None = None
    """The boot order the virtual machine asks for (`spec.bootOrder`),
    applied at the next restart. Set by the single-VM read only; absent
    means the built-in order."""

    capabilities: t.Any = None
    """Observed guest capabilities: which consoles are attached, whether the
    guest agent is connected, and the guest OS when it reports one. Absent
    until the platform has seen a `VirtualMachineInstance`."""

    conditions: t.Any = None

    description: str | None = None

    desktop: VirtualMachineDesktopResponse | None = None

    egress: WorkloadEgress | None = None

    egress_status: WorkloadEgressStatus | None = None

    import_progress: int | None = None
    """Percentage of the root disk imported so far; present only while the
    import runs."""

    install_media: InstallMedia | None = None

    ip_address: str | None = None

    media: list[VirtualMachineMediaDto] | None = None
    """The ISO images the virtual machine asks for as CD-ROMs (`spec.media`),
    applied at the next restart. Set by the single-VM read only."""

    pending_restart: bool | None = None
    """Whether the virtual machine has changes only a restart applies (its
    `RestartRequired` condition is True; the reason says which kind).
    Absent from an older console."""

    phase: str | None = None

    placement: WorkloadPlacementView | None = None

    port_forward: bool | None = None
    """Whether the owner turned port forwarding on for this VM (`spec.portForward`), as the
    platform last reported it. Tunnels open only while the platform's rules allow them too.
    Absent reads as off."""

    port_forward_allowed: bool | None = None
    """Whether the platform allows port forwarding for this VM's organization:
    the effective `virtual_machines_port_forward` security rule, which folds
    in the platform-wide `port_forward` rule and the availability. Off means
    a platform administrator must allow it before the owner's flag
    (`port_forward`) can take effect. Read-only, never accepted as input.
    An older console does not send it."""

    root_disk_released: bool | None = None
    """Whether the root disk was handed over to a volume (`spec.rootDisk.released`). Set by the
    single-VM read only; absent means the virtual machine still owns its root disk."""

    user_data_secret_name: str | None = None

    vmi_name: str | None = None

    volume_backup_enabled: bool | None = None
    """Whether the root disk is backed up (`spec.volumeBackup`). Set by the single-VM read only;
    `null` elsewhere or when the resource could not be read."""

    volume_backup_target: str | None = None
    """The backup target (its name) the root disk's points go to, `null` for the platform's."""
