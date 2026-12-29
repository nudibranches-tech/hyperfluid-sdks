# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class QueryHistoryEntry(BaseModel):
    """The `QueryHistoryEntry` object."""

    created_at: datetime

    data_dock_id: UUID

    id: UUID

    organization_id: UUID

    sql_text: str

    status: str

    user_id: UUID

    analysis_time_ms: int | None = None

    bytes_scanned: int | None = None

    cpu_time_ms: int | None = None

    error_message: str | None = None

    executed_as_service_account_id: UUID | None = None
    """The service account that ran this query, and whose rights applied to it."""

    execution_time_ms: int | None = None

    output_bytes: int | None = None

    output_rows: int | None = None

    peak_memory_bytes: int | None = None

    physical_input_bytes: int | None = None

    physical_input_rows: int | None = None

    planning_time_ms: int | None = None

    queued_time_ms: int | None = None

    result_data: t.Any = None
    """The output of a scheduled run, `{columns, rows, total_rows, truncated}`. Returned
    when a single entry is read, never in a list."""

    rows_returned: int | None = None

    saved_query_id: UUID | None = None

    scheduled_query_id: UUID | None = None
    """Set when a scheduler triggered this run, to the id of the saved query
    whose `schedule` came due — `saved_query_id` alone cannot tell a
    scheduled run from a user clicking Run on the same saved query."""

    statement_type: str | None = None

    trino_query_id: str | None = None
