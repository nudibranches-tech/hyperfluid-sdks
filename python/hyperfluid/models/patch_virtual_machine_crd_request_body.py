# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .placement_edit_dto import PlacementEditDto, PlacementEditDtoParam
    from .virtual_machine_port_dto import (
        VirtualMachinePortDto,
        VirtualMachinePortDtoParam,
    )
    from .volume_backup_input import VolumeBackupInput, VolumeBackupInputParam


@dataclasses.dataclass(kw_only=True)
class PatchVirtualMachineCrdRequestBody(BaseModel):
    """The `PatchVirtualMachineCrdRequestBody` object."""

    description: str | None | Unset = UNSET
    """Optional description (DB-only, not stored in CRD)."""

    network_ports: (
        t.Sequence[VirtualMachinePortDto | VirtualMachinePortDtoParam] | None | Unset
    ) = UNSET
    """The ports the guest serves, replacing the declared ones. Only declared
    ports are reachable from the rest of the environment. Absent leaves the
    declaration untouched; an empty list closes every port. Takes effect
    within seconds, without a restart."""

    placement: PlacementEditDto | PlacementEditDtoParam | None | Unset = UNSET

    port_forward: bool | None | Unset = UNSET
    """Turn port forwarding on (`true`) or off (`false`) for this VM
    (ADR-0062). Absent leaves it untouched. `true` is refused with 403
    `PORT_FORWARD_DISABLED` while the platform keeps port forwarding off."""

    remove_install_media: bool | None | Unset = UNSET
    """Set to `true` to detach the installation media of a VM installed from
    an installer image. Takes effect at the next restart."""

    running: bool | None | Unset = UNSET
    """Set to `true` to start the VM, `false` to stop it."""

    tags: list[str] | None | Unset = UNSET
    """User-defined tags (DB-only, not stored in CRD)."""

    volume_backup: VolumeBackupInput | VolumeBackupInputParam | None | Unset = UNSET


class PatchVirtualMachineCrdRequestBodyParam(t.TypedDict, total=False):
    """The JSON of :class:`PatchVirtualMachineCrdRequestBody` as a dict, keyed by its JSON names: methods take either."""

    description: str | None
    """Optional description (DB-only, not stored in CRD)."""

    network_ports: t.Sequence[VirtualMachinePortDto | VirtualMachinePortDtoParam] | None
    """The ports the guest serves, replacing the declared ones. Only declared
    ports are reachable from the rest of the environment. Absent leaves the
    declaration untouched; an empty list closes every port. Takes effect
    within seconds, without a restart."""

    placement: PlacementEditDto | PlacementEditDtoParam | None

    port_forward: bool | None
    """Turn port forwarding on (`true`) or off (`false`) for this VM
    (ADR-0062). Absent leaves it untouched. `true` is refused with 403
    `PORT_FORWARD_DISABLED` while the platform keeps port forwarding off."""

    remove_install_media: bool | None
    """Set to `true` to detach the installation media of a VM installed from
    an installer image. Takes effect at the next restart."""

    running: bool | None
    """Set to `true` to start the VM, `false` to stop it."""

    tags: list[str] | None
    """User-defined tags (DB-only, not stored in CRD)."""

    volume_backup: VolumeBackupInput | VolumeBackupInputParam | None
