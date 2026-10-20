# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .virtual_machine_image_catalog_source import VirtualMachineImageCatalogSource


@dataclasses.dataclass(kw_only=True)
class VirtualMachineImageCatalog(BaseModel):
    """The `VirtualMachineImageCatalog` object."""

    sources: list[VirtualMachineImageCatalogSource]
    """Only sources with at least one enabled image."""
