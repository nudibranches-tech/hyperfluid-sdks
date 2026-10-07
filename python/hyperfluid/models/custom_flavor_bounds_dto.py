# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CustomFlavorBoundsDto(BaseModel):
    """The envelope a `custom` flavor must fit in, as quantity strings."""

    cpu_max: str

    cpu_min: str

    disk_max: str

    disk_min: str

    memory_max: str

    memory_min: str
