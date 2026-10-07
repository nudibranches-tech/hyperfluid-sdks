# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .resource_tier_catalog_entry import ResourceTierCatalogEntry


@dataclasses.dataclass(kw_only=True)
class ResourceTierCatalogResponse(BaseModel):
    """The `ResourceTierCatalogResponse` object."""

    tiers: list[ResourceTierCatalogEntry]
