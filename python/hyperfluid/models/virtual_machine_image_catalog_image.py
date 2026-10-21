# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .vm_image_kind import VmImageKind


@dataclasses.dataclass(kw_only=True)
class VirtualMachineImageCatalogImage(BaseModel):
    """One image a tenant may boot."""

    description: str
    """What the platform team wrote about the image."""

    key: str
    """Object key. Sent back as `image_key` when creating the VM."""

    kind: VmImageKind | None = None
