# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .virtual_machine_port_dto import (
        VirtualMachinePortDto,
        VirtualMachinePortDtoParam,
    )
    from .volume_backup_input import VolumeBackupInput, VolumeBackupInputParam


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
    """VM name, used as the CRD metadata.name and, with a `vm-` prefix, as the
    name of its in-environment Service. Must be a DNS label of at most 60
    characters."""

    description: str | None | Unset = UNSET
    """Optional description (DB-only)."""

    network_ports: (
        t.Sequence[VirtualMachinePortDto | VirtualMachinePortDtoParam] | None | Unset
    ) = UNSET
    """The ports the guest serves. Only declared ports are reachable from the
    rest of the environment, and the VM gets a stable address
    (`vm-<name>`). Absent or empty declares none: the VM is closed to its
    environment until ports are declared."""

    port_forward: bool | None | Unset = UNSET
    """Turn port forwarding on for this VM (ADR-0062). Absent writes nothing
    into the spec, which reads as off. `true` is refused with 403
    `PORT_FORWARD_DISABLED` while the platform keeps port forwarding off."""

    running: bool | None = None
    """Whether the VM should be running after creation."""

    tags: list[str] | None = None
    """User-defined tags (DB-only)."""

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
    """VM name, used as the CRD metadata.name and, with a `vm-` prefix, as the
    name of its in-environment Service. Must be a DNS label of at most 60
    characters."""


class CreateVirtualMachineCrdRequestBodyParam(
    _CreateVirtualMachineCrdRequestBodyParamRequired, total=False
):
    """The JSON of :class:`CreateVirtualMachineCrdRequestBody` as a dict, keyed by its JSON names: methods take either."""

    description: str | None
    """Optional description (DB-only)."""

    network_ports: t.Sequence[VirtualMachinePortDto | VirtualMachinePortDtoParam] | None
    """The ports the guest serves. Only declared ports are reachable from the
    rest of the environment, and the VM gets a stable address
    (`vm-<name>`). Absent or empty declares none: the VM is closed to its
    environment until ports are declared."""

    port_forward: bool | None
    """Turn port forwarding on for this VM (ADR-0062). Absent writes nothing
    into the spec, which reads as off. `true` is refused with 403
    `PORT_FORWARD_DISABLED` while the platform keeps port forwarding off."""

    running: bool
    """Whether the VM should be running after creation."""

    tags: list[str]
    """User-defined tags (DB-only)."""

    user_data_secret_name: str | None
    """Name of a secret-manager entry holding cloud-init user-data. Consumed
    once at first boot, so it cannot be changed afterwards."""

    volume_backup: VolumeBackupInput | VolumeBackupInputParam | None
