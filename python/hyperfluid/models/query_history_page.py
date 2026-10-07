# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .query_history_entry import QueryHistoryEntry


@dataclasses.dataclass(kw_only=True)
class QueryHistoryPage(BaseModel):
    """One page of `GET /api/v1/tiny-query/history`. Shape mirrors
    `SavedQueriesPage`/`PipelinesPage`."""

    data: list[QueryHistoryEntry]

    limit: int

    page: int

    total: int
