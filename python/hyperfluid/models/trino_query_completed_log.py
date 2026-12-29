# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class TrinoQueryCompletedLog(BaseModel):
    """A query-completion event, distilled from Trino's `QueryCompletedEvent`."""

    columns_accessed: list[str]
    """`catalog.schema.table.column`, from `metadata.tables[].columns[]`."""

    completed_at: datetime

    created_at: datetime

    data_dock_id: UUID
    """Id of the data dock the query ran on."""

    event: dict[str, t.Any]
    """The event as Trino sent it, without its largest statistics, and with warnings reduced to
    `{code, message}`."""

    query_id: str

    query_state: str
    """`FINISHED` / `FAILED` (Trino's `QueryState` enum, passed through verbatim)."""

    sql: str
    """The SQL statement as the caller wrote it, possibly shortened. The `/* hf_trace:… */` comment
    Hyperfluid's own clients attach is in `client_trace_tag` instead."""

    sql_fingerprint: str
    """Fingerprint of the statement: literals and whitespace are ignored, so re-runs of one
    dashboard query share a value to group on."""

    sql_truncated: bool

    tables_touched: list[str]

    client_source: str | None = None

    client_trace_tag: str | None = None
    """The `hf_trace:` tag the submitting Hyperfluid client put in the
    statement — tinyQuery's history entry id, or Bifrost's access-event
    `query_id` — so the audit trace joins back to that client's own record.
    Absent for any other client (`trino-cli`, a JDBC driver, …)."""

    cpu_time_ms: int | None = None

    error_code: str | None = None

    failure_message: str | None = None

    input_bytes: int | None = None

    input_rows: int | None = None

    output_bytes: int | None = None

    output_rows: int | None = None

    peak_memory_bytes: int | None = None

    query_type: str | None = None
    """Trino's `QueryType` (`SELECT`, `INSERT`, `DATA_DEFINITION`, …) from
    `context.queryType`; absent on rows ingested before it was distilled."""

    queued_time_ms: int | None = None

    update_type: str | None = None

    wall_time_ms: int | None = None
