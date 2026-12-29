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

    fts_succeeded: bool | None = None
    """Whether the full-text half of the search ran. When false, the results
    come from the vector half alone. Absent when the search backend is a
    version that does not report it."""

    vector_fallback: bool | None = None
    """Whether the query was matched on its spelling (character n-grams) instead
    of its meaning, because no embedding model is configured. Absent when the
    search backend is a version that does not report it."""

    vector_succeeded: bool | None = None
    """Whether the vector half of the search ran. When false, the results come
    from the full-text half alone: nothing was matched by meaning. Absent
    when the search backend is a version that does not report it."""
