# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .access_line import AccessLine
    from .inventory_counts import InventoryCounts


@dataclasses.dataclass(kw_only=True)
class AccessInventoryPage(BaseModel):
    """One page of the inventory."""

    counts: InventoryCounts

    lines: list[AccessLine]

    people: int
    """Distinct people among those lines."""

    service_accounts: int
    """Distinct service accounts among those lines."""

    total: int
    """Lines that answer the filter, over every page."""

    next_cursor: str | None = None
    """Pass it back as `cursor` for the next page; absent on the last."""
