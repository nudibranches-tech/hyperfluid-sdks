# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .placement_edit_dto import PlacementEditDto, PlacementEditDtoParam
    from .virtual_machine_boot_disk_patch import (
        VirtualMachineBootDiskPatch,
        VirtualMachineBootDiskPatchParam,
    )
    from .virtual_machine_media_dto import (
        VirtualMachineMediaDto,
        VirtualMachineMediaDtoParam,
    )
    from .virtual_machine_port_dto import (
        VirtualMachinePortDto,
        VirtualMachinePortDtoParam,
    )
    from .virtual_machine_resources_patch import (
        VirtualMachineResourcesPatch,
        VirtualMachineResourcesPatchParam,
    )
    from .volume_backup_input import VolumeBackupInput, VolumeBackupInputParam


@dataclasses.dataclass(kw_only=True)
class PatchVirtualMachineCrdRequestBody(BaseModel):
    """The `PatchVirtualMachineCrdRequestBody` object."""

    boot_disk: (
        VirtualMachineBootDiskPatch | VirtualMachineBootDiskPatchParam | None | Unset
    ) = UNSET

    boot_order: list[str] | None | Unset = UNSET
    """The boot order, replacing the spec's (ADR-0079 D6): `rootDisk`,
    `bootDisk`, `installer` or `media:<name>`, at most 5, distinct. It
    sets the boot precedence: boot-layout devices it leaves out still boot
    after it, in the built-in order. Staged. `[]` returns to the built-in
    order; absent leaves it untouched."""

    description: str | None | Unset = UNSET
    """Optional description (DB-only, not stored in CRD)."""

    media: (
        t.Sequence[VirtualMachineMediaDto | VirtualMachineMediaDtoParam] | None | Unset
    ) = UNSET
    """The ISO images attached as CD-ROMs (at most 2), replacing the spec's
    (ADR-0079 D6). Staged: applied at the next restart or start, each
    imported as soon as it is staged. `[]` removes them all; absent leaves
    them untouched. Images come from the media catalogue
    (`GET …/virtual-machines/{instance_id}/media-catalog`)."""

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

    resources: (
        VirtualMachineResourcesPatch | VirtualMachineResourcesPatchParam | None | Unset
    ) = UNSET

    running: bool | None | Unset = UNSET
    """Set to `true` to start the VM, `false` to stop it."""

    tags: list[str] | None | Unset = UNSET
    """User-defined tags (DB-only, not stored in CRD)."""

    volume_backup: VolumeBackupInput | VolumeBackupInputParam | None | Unset = UNSET


class PatchVirtualMachineCrdRequestBodyParam(t.TypedDict, total=False):
    """The JSON of :class:`PatchVirtualMachineCrdRequestBody` as a dict, keyed by its JSON names: methods take either."""

    boot_disk: VirtualMachineBootDiskPatch | VirtualMachineBootDiskPatchParam | None

    boot_order: list[str] | None
    """The boot order, replacing the spec's (ADR-0079 D6): `rootDisk`,
    `bootDisk`, `installer` or `media:<name>`, at most 5, distinct. It
    sets the boot precedence: boot-layout devices it leaves out still boot
    after it, in the built-in order. Staged. `[]` returns to the built-in
    order; absent leaves it untouched."""

    description: str | None
    """Optional description (DB-only, not stored in CRD)."""

    media: t.Sequence[VirtualMachineMediaDto | VirtualMachineMediaDtoParam] | None
    """The ISO images attached as CD-ROMs (at most 2), replacing the spec's
    (ADR-0079 D6). Staged: applied at the next restart or start, each
    imported as soon as it is staged. `[]` removes them all; absent leaves
    them untouched. Images come from the media catalogue
    (`GET …/virtual-machines/{instance_id}/media-catalog`)."""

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

    resources: VirtualMachineResourcesPatch | VirtualMachineResourcesPatchParam | None

    running: bool | None
    """Set to `true` to start the VM, `false` to stop it."""

    tags: list[str] | None
    """User-defined tags (DB-only, not stored in CRD)."""

    volume_backup: VolumeBackupInput | VolumeBackupInputParam | None
