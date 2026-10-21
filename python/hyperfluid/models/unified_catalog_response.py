# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .table_data_product_response import TableDataProductResponse


@dataclasses.dataclass(kw_only=True)
class UnifiedCatalogResponse(BaseModel):
    """The `UnifiedCatalogResponse` object."""

    by_catalog: dict[str, list[str]]

    by_data_dock: dict[str, list[str]]

    by_schema: dict[str, list[str]]

    data_dock_counts: dict[str, int]

    last_updated: datetime

    search_index: dict[str, list[str]]

    tables: dict[str, TableDataProductResponse]

    total_count: int

    unavailable_data_docks: list[str] | None = None
    """Docks left out because their policy engine could not say what the caller may see."""
