# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .placement_group_default import PlacementGroupDefault
    from .placement_group_option import PlacementGroupOption
    from .placement_product import PlacementProduct
    from .spread_level import SpreadLevel


@dataclasses.dataclass(kw_only=True)
class PlacementGroupListing(BaseModel):
    """The placements an organization may choose, for one harbor and product."""

    choice_allowed: bool
    """The asked product takes a tenant choice (D8: virtual machines do,
    dev workstations take their defaults only). `false` without a
    product. The console shows its picker only when this is `true` and
    there is more than one option (D5)."""

    items: list[PlacementGroupOption]
    """The shared pool first, then the groups by id."""

    spread: SpreadLevel

    default: PlacementGroupDefault | None = None

    product: PlacementProduct | None = None
