# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .audit_actor_kind import AuditActorKind
    from .audit_entry_kind import AuditEntryKind
    from .audit_log_event import AuditLogEvent


@dataclasses.dataclass(kw_only=True)
class AuditLogPageAuditEntryDataItem(BaseModel):
    """One row in the unified audit log; a query and an event share the same columns."""

    actor_kind: AuditActorKind

    columns_accessed: list[str]
    """`catalog.schema.table.column`, from `metadata.tables[].columns[]`."""

    event_type: str
    """The bronze `event_type` (`data_dock_opa_evaluation`, `console_authz_decision`, …)."""

    id: str
    """`query_id` for a query, `record_id` for an event — the drill-down key."""

    kind: AuditEntryKind

    oauth_id: str

    organization_id: UUID
    """Always the row's real org, projected on every branch of the union — including on the
    cross-org internal read, where it is what lets the cockpit label/filter the merged stream
    client-side (the cockpit maps ids to names itself via its own org list, never the reverse)."""

    resources: list[str]
    """Tables touched (query) or the single resource id (event), best-effort."""

    timestamp: datetime
    """When the action happened (a query's start, an event's original timestamp)."""

    action: str | None = None
    """The OPA operation for an event (`GetObject`, …); `None` for a query row."""

    allow: bool | None = None
    """Overall verdict; `None` when no boolean decision contributed one (filter-only)."""

    client_source: str | None = None
    """`context.source` — the client that submitted the query (`trino-cli`, `bifrost`, …)."""

    client_trace_tag: str | None = None
    """The submitting Hyperfluid client's own id for the statement (tinyQuery
    history id, Bifrost access-event `query_id`); `None` for other clients."""

    completed_at: datetime | None = None

    cpu_time_ms: int | None = None

    data_dock_id: str | None = None

    decision_count: int | None = None
    """Number of OPA decisions compacted into a query row; `None` for events."""

    error_code: str | None = None

    event: AuditLogEvent | None = None

    failure_message: str | None = None

    ingested_at: datetime | None = None
    """When the platform received the (last) decision behind this row — the arrival-time twin of
    `timestamp`, so a reader can tell a late-arriving row from a late-happening one."""

    input_bytes: int | None = None

    input_rows: int | None = None

    output_bytes: int | None = None

    output_rows: int | None = None

    peak_memory_bytes: int | None = None

    platform_client_id: str | None = None
    """Set only when `actor_kind` is `platform` — the provisioned client's
    Keycloak `client_id` (`<dock>-bifrost-sa`, `<org>-storage-sa`, …)."""

    query_state: str | None = None
    """`FINISHED` / `FAILED` (Trino's own `QueryState`, passed through verbatim)."""

    queued_time_ms: int | None = None

    restricted: bool | None = None
    """The query ran but a row filter or column mask shaped the result. Query rows only."""

    service_account_id: UUID | None = None
    """Set only when `actor_kind` is `service_account` — the console
    `service_accounts.id`, so the UI can link to the account."""

    service_account_name: str | None = None

    source: str | None = None
    """`trino` / `s3-gateway` / `console` — origin of the action."""

    sql: str | None = None
    """The rest of this block is populated only once the Trino query-completion
    listener's event has landed for this query (ADR-0040 roadmap item 4) —
    `None`/empty on a query row until then, and always `None`/empty on an
    event row (the `access_events` branch of the union projects NULLs)."""

    sql_truncated: bool | None = None

    update_type: str | None = None

    user_email: str | None = None

    user_name: str | None = None

    wall_time_ms: int | None = None
