# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .query_result_column import QueryResultColumn


@dataclasses.dataclass(kw_only=True)
class QueryResult(BaseModel):
    """The `QueryResult` object."""

    columns: list[QueryResultColumn]

    execution_time_ms: int

    has_more: bool

    query_id: UUID

    rows: list[list[t.Any]]

    total_rows: int

    trino_query_id: str | None = None
