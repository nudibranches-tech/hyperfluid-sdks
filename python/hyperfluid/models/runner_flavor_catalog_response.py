# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .custom_flavor_bounds_dto import CustomFlavorBoundsDto
    from .runner_flavor_catalog_entry import RunnerFlavorCatalogEntry
    from .runner_flavor_name import RunnerFlavorName


@dataclasses.dataclass(kw_only=True)
class RunnerFlavorCatalogResponse(BaseModel):
    """The platform's runner sizing catalog."""

    custom_bounds: CustomFlavorBoundsDto

    default_flavor: RunnerFlavorName

    flavors: list[RunnerFlavorCatalogEntry]
