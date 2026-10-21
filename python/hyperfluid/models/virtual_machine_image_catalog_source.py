# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .virtual_machine_image_catalog_image import VirtualMachineImageCatalogImage


@dataclasses.dataclass(kw_only=True)
class VirtualMachineImageCatalogSource(BaseModel):
    """An image source and the images it offers.

    Carries no endpoint, bucket or credential: where the platform keeps its
    images is not a tenant's business."""

    images: list[VirtualMachineImageCatalogImage]

    name: str
    """Sent back as `image_source_ref` when creating the VM."""
