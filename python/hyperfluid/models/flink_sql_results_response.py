# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .flink_sql_column_dto import FlinkSqlColumnDto


@dataclasses.dataclass(kw_only=True)
class FlinkSqlResultsResponse(BaseModel):
    """One page of an operation's results."""

    columns: list[FlinkSqlColumnDto]

    end_of_stream: bool

    rows: list[list[dict[str, t.Any]]]
    """One array per row, one JSON value per column. At most 1000 rows per operation."""

    truncated: bool
    """Rows were dropped to stay within the 1000-row cap. No page follows."""

    next_token: str | None = None
    """Pass it as `token` to fetch the next page; absent when there is no next page."""
