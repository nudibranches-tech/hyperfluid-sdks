# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .runner_flavor_name import RunnerFlavorName
    from .runner_resources_dto import RunnerResourcesDto


@dataclasses.dataclass(kw_only=True)
class RunnerFlavorCatalogEntry(BaseModel):
    """One rung of the catalog."""

    flavor: RunnerFlavorName

    resources: RunnerResourcesDto
