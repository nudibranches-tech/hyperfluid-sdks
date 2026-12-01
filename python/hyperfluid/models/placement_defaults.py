# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .placement_default_item import PlacementDefaultItem


@dataclasses.dataclass(kw_only=True)
class PlacementDefaults(BaseModel):
    """The defaults an organization has set (D5), per product and level."""

    items: list[PlacementDefaultItem]
    """Sorted by product, organization level first, then harbor."""
