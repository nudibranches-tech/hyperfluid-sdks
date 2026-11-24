# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AttachVirtualMachineDiskRequestBody(BaseModel):
    """The `AttachVirtualMachineDiskRequestBody` object."""

    serial: str
    """What the guest finds the disk by, `/dev/disk/by-id/virtio-<serial>`:
    1 to 20 characters of letters, digits, `_`, `.`, `+` and `-`, unique on
    the virtual machine. It belongs to the attachment, not to the volume."""

    volume_name: str
    """Name of a volume of the virtual machine's environment."""


class AttachVirtualMachineDiskRequestBodyParam(t.TypedDict):
    """The JSON of :class:`AttachVirtualMachineDiskRequestBody` as a dict, keyed by its JSON names: methods take either."""

    serial: str
    """What the guest finds the disk by, `/dev/disk/by-id/virtio-<serial>`:
    1 to 20 characters of letters, digits, `_`, `.`, `+` and `-`, unique on
    the virtual machine. It belongs to the attachment, not to the volume."""

    volume_name: str
    """Name of a volume of the virtual machine's environment."""
