# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .inventory_kind import InventoryKind
    from .resource_item import ResourceItem


@dataclasses.dataclass(kw_only=True)
class OrgResourcesResponse(BaseModel):
    """The `OrgResourcesResponse` object."""

    items: list[ResourceItem]

    kinds: list[InventoryKind]
    """The kinds the caller may see some of, whatever the filters: the
    products the organization has and the caller's list pages would show."""

    page: int

    per_page: int

    total: int
