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
    """The service account whose token actually executed this run, and which
    Trino/OPA therefore authorized it as.

    Distinct from `user_id`, which is who the run is attributed to. For an
    interactive run they are the same person and this is `None`. For a
    scheduled run they differ by design (see ADR-0041): the query belongs
    to its author, but it reads the data as the account assigned to it.
    Recorded per run rather than derived from the schedule, because a
    schedule's account can be reassigned and the audit question is about
    the identity that held the token at run time."""

    execution_time_ms: int | None = None

    output_bytes: int | None = None

    output_rows: int | None = None

    peak_memory_bytes: int | None = None

    physical_input_bytes: int | None = None

    physical_input_rows: int | None = None

    planning_time_ms: int | None = None

    queued_time_ms: int | None = None

    result_data: t.Any = None
    """The run's actual output — `{columns, rows, total_rows, truncated}` —
    populated only for scheduled runs (`scheduled_query_id.is_some()`),
    capped to `MAX_STORED_RESULT_ROWS`. `None` on every row returned by
    `list()` (kept out of that query to stay light for the interactive
    History tab); only a single-entry fetch selects it."""

    rows_returned: int | None = None

    saved_query_id: UUID | None = None

    scheduled_query_id: UUID | None = None
    """Set when a scheduler triggered this run, to the id of the saved query
    whose `schedule` came due — `saved_query_id` alone cannot tell a
    scheduled run from a user clicking Run on the same saved query.

    Reserved by the original SQL Runner design (PRD-001), which modelled a
    scheduled query as its own entity. A schedule is a property of a saved
    query instead, so this now points at that saved query rather than at a
    separate row. Populated whenever a run is schedule-triggered — the
    cron poller or an on-demand `run_saved_query` call — and `None` for
    ordinary interactive runs."""

    statement_type: str | None = None

    trino_query_id: str | None = None
