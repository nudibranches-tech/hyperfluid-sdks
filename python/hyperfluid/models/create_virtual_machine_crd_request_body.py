# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .create_virtual_machine_desktop_body import (
        CreateVirtualMachineDesktopBody,
        CreateVirtualMachineDesktopBodyParam,
    )
    from .virtual_machine_port_dto import (
        VirtualMachinePortDto,
        VirtualMachinePortDtoParam,
    )
    from .volume_backup_input import VolumeBackupInput, VolumeBackupInputParam
    from .workload_egress import WorkloadEgress, WorkloadEgressParam


@dataclasses.dataclass(kw_only=True)
class CreateVirtualMachineCrdRequestBody(BaseModel):
    """The `CreateVirtualMachineCrdRequestBody` object."""

    cpu: str
    """Number of vCPUs, e.g. "2"."""

    disk: str
    """Root disk size, e.g. "40Gi"."""

    image_key: str
    """Object key of an enabled image of that source, from the image catalog."""

    image_source_ref: str
    """Name of the platform image source, from the image catalog."""

    memory: str
    """Guest memory, e.g. "4Gi"."""

    name: str
    """VM name, a DNS label of at most 60 characters. With a `vm-` prefix, it is
    also the name the VM is reached by inside its environment."""

    description: str | None | Unset = UNSET
    """Optional description."""

    desktop: (
        CreateVirtualMachineDesktopBody
        | CreateVirtualMachineDesktopBodyParam
        | None
        | Unset
    ) = UNSET

    egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET

    network_ports: (
        t.Sequence[VirtualMachinePortDto | VirtualMachinePortDtoParam] | None | Unset
    ) = UNSET
    """The ports the guest serves. Only declared ports are reachable from the
    rest of the environment, and the VM gets a stable address
    (`vm-<name>`). Absent or empty declares none: the VM is closed to its
    environment until ports are declared."""

    placement_group: str | None | Unset = UNSET
    """The placement group to run in, `shared-pool` included.
    Absent takes the defaults, resolved by the platform when the VM is
    created and never written into the VM. A group that does not exist or
    that the organization may not use is refused with 422
    `PLACEMENT_GROUP_NOT_USABLE`; a root disk that could only land on
    storage not serving the group with 422 `STORAGE_NOT_SERVING`."""

    port_forward: bool | None | Unset = UNSET
    """Turn port forwarding on for this VM. Absent writes nothing
    into the spec, which reads as off. `true` is refused with 403
    `PORT_FORWARD_DISABLED` while the platform keeps port forwarding off."""

    root_disk_volume_backend: str | None | Unset = UNSET
    """The volume backend of the root disk. Absent lets the platform choose
    (the environment, organization or platform default, else the cluster's
    default storage class). Fixed at creation."""

    running: bool | None = None
    """Whether the VM should be running after creation."""

    tags: list[str] | None = None
    """User-defined tags."""

    user_data_secret_name: str | None | Unset = UNSET
    """Name of a secret-manager entry holding cloud-init user-data. Consumed
    once at first boot, so it cannot be changed afterwards."""

    volume_backup: VolumeBackupInput | VolumeBackupInputParam | None | Unset = UNSET


class _CreateVirtualMachineCrdRequestBodyParamRequired(t.TypedDict):
    cpu: str
    """Number of vCPUs, e.g. "2"."""

    disk: str
    """Root disk size, e.g. "40Gi"."""

    image_key: str
    """Object key of an enabled image of that source, from the image catalog."""

    image_source_ref: str
    """Name of the platform image source, from the image catalog."""

    memory: str
    """Guest memory, e.g. "4Gi"."""

    name: str
    """VM name, a DNS label of at most 60 characters. With a `vm-` prefix, it is
    also the name the VM is reached by inside its environment."""


class CreateVirtualMachineCrdRequestBodyParam(
    _CreateVirtualMachineCrdRequestBodyParamRequired, total=False
):
    """The JSON of :class:`CreateVirtualMachineCrdRequestBody` as a dict, keyed by its JSON names: methods take either."""

    description: str | None
    """Optional description."""

    desktop: (
        CreateVirtualMachineDesktopBody | CreateVirtualMachineDesktopBodyParam | None
    )

    egress: WorkloadEgress | WorkloadEgressParam | None

    network_ports: t.Sequence[VirtualMachinePortDto | VirtualMachinePortDtoParam] | None
    """The ports the guest serves. Only declared ports are reachable from the
    rest of the environment, and the VM gets a stable address
    (`vm-<name>`). Absent or empty declares none: the VM is closed to its
    environment until ports are declared."""

    placement_group: str | None
    """The placement group to run in, `shared-pool` included.
    Absent takes the defaults, resolved by the platform when the VM is
    created and never written into the VM. A group that does not exist or
    that the organization may not use is refused with 422
    `PLACEMENT_GROUP_NOT_USABLE`; a root disk that could only land on
    storage not serving the group with 422 `STORAGE_NOT_SERVING`."""

    port_forward: bool | None
    """Turn port forwarding on for this VM. Absent writes nothing
    into the spec, which reads as off. `true` is refused with 403
    `PORT_FORWARD_DISABLED` while the platform keeps port forwarding off."""

    root_disk_volume_backend: str | None
    """The volume backend of the root disk. Absent lets the platform choose
    (the environment, organization or platform default, else the cluster's
    default storage class). Fixed at creation."""

    running: bool
    """Whether the VM should be running after creation."""

    tags: list[str]
    """User-defined tags."""

    user_data_secret_name: str | None
    """Name of a secret-manager entry holding cloud-init user-data. Consumed
    once at first boot, so it cannot be changed afterwards."""

    volume_backup: VolumeBackupInput | VolumeBackupInputParam | None
