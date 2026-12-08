# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .disk_apply_mode import DiskApplyMode, DiskApplyModeLiteral


@dataclasses.dataclass(kw_only=True)
class AttachVirtualMachineDiskRequestBody(BaseModel):
    """The `AttachVirtualMachineDiskRequestBody` object."""

    serial: str
    """What the guest finds the disk by, `/dev/disk/by-id/virtio-<serial>`:
    1 to 20 characters of letters, digits, `_`, `.`, `+` and `-`, unique on
    the virtual machine. It belongs to the attachment, not to the volume."""

    volume_name: str
    """Name of a volume of the virtual machine's environment."""

    apply: DiskApplyMode | DiskApplyModeLiteral | None | Unset = UNSET

    reason: str | None | Unset = UNSET
    """Why the disk of a desktop that is not yours is changed (1 to 500
    characters). Required when the virtual machine is a desktop and the
    caller is not its owner, where the change is break-glass (ADR-0078,
    C-BG-1) and is audited with it; ignored otherwise."""


class _AttachVirtualMachineDiskRequestBodyParamRequired(t.TypedDict):
    serial: str
    """What the guest finds the disk by, `/dev/disk/by-id/virtio-<serial>`:
    1 to 20 characters of letters, digits, `_`, `.`, `+` and `-`, unique on
    the virtual machine. It belongs to the attachment, not to the volume."""

    volume_name: str
    """Name of a volume of the virtual machine's environment."""


class AttachVirtualMachineDiskRequestBodyParam(
    _AttachVirtualMachineDiskRequestBodyParamRequired, total=False
):
    """The JSON of :class:`AttachVirtualMachineDiskRequestBody` as a dict, keyed by its JSON names: methods take either."""

    apply: DiskApplyMode | DiskApplyModeLiteral | None

    reason: str | None
    """Why the disk of a desktop that is not yours is changed (1 to 500
    characters). Required when the virtual machine is a desktop and the
    caller is not its owner, where the change is break-glass (ADR-0078,
    C-BG-1) and is audited with it; ignored otherwise."""
