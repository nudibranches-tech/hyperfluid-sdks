# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .data_dock_search_result_item import DataDockSearchResultItem


@dataclasses.dataclass(kw_only=True)
class DataDockSearchResponse(BaseModel):
    """The `DataDockSearchResponse` object."""

    results: list[DataDockSearchResultItem]

    took_ms: int

    total: int
