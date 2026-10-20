// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    audit_actor_kind::AuditActorKind, audit_entry_kind::AuditEntryKind,
    audit_log_event::AuditLogEvent,
};

/// One row in the unified audit log; a query and an event share the same columns.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AuditLogPageAuditEntryDataItem {
    /// The OPA operation for an event (`GetObject`, …); `None` for a query row.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub action: Option<String>,

    pub actor_kind: AuditActorKind,

    /// Overall verdict; `None` when no boolean decision contributed one (filter-only).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub allow: Option<bool>,

    /// `context.source` — the client that submitted the query (`trino-cli`, `bifrost`, …).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub client_source: Option<String>,

    /// The submitting Hyperfluid client's own id for the statement (tinyQuery
    /// history id, Bifrost access-event `query_id`); `None` for other clients.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub client_trace_tag: Option<String>,

    /// `catalog.schema.table.column`, from `metadata.tables[].columns[]`.
    pub columns_accessed: Vec<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub completed_at: Option<chrono::DateTime<chrono::Utc>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub cpu_time_ms: Option<i64>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub data_dock_id: Option<String>,

    /// Number of OPA decisions compacted into a query row; `None` for events.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub decision_count: Option<i64>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub error_code: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub event: Option<AuditLogEvent>,

    /// The bronze `event_type` (`data_dock_opa_evaluation`, `console_authz_decision`, …).
    pub event_type: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub failure_message: Option<String>,

    /// `query_id` for a query, `record_id` for an event — the drill-down key.
    pub id: String,

    /// When the platform received the (last) decision behind this row — the arrival-time twin of
    /// `timestamp`, so a reader can tell a late-arriving row from a late-happening one.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub ingested_at: Option<chrono::DateTime<chrono::Utc>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub input_bytes: Option<i64>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub input_rows: Option<i64>,

    pub kind: AuditEntryKind,

    pub oauth_id: String,

    /// Always the row's real org, projected on every branch of the union — including on the
    /// cross-org internal read, where it is what lets the cockpit label/filter the merged stream
    /// client-side (the cockpit maps ids to names itself via its own org list, never the reverse).
    pub organization_id: uuid::Uuid,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub output_bytes: Option<i64>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub output_rows: Option<i64>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub peak_memory_bytes: Option<i64>,

    /// Set only when `actor_kind` is `platform` — the provisioned client's
    /// Keycloak `client_id` (`<dock>-bifrost-sa`, `<org>-storage-sa`, …).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub platform_client_id: Option<String>,

    /// `FINISHED` / `FAILED` (Trino's own `QueryState`, passed through verbatim).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub query_state: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub queued_time_ms: Option<i64>,

    /// Tables touched (query) or the single resource id (event), best-effort.
    pub resources: Vec<String>,

    /// The query ran but a row filter or column mask shaped the result. Query rows only.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub restricted: Option<bool>,

    /// Set only when `actor_kind` is `service_account` — the console
    /// `service_accounts.id`, so the UI can link to the account.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub service_account_id: Option<uuid::Uuid>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub service_account_name: Option<String>,

    /// `trino` / `s3-gateway` / `console` — origin of the action.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub source: Option<String>,

    /// The rest of this block is populated only once the Trino query-completion
    /// listener's event has landed for this query (ADR-0040 roadmap item 4) —
    /// `None`/empty on a query row until then, and always `None`/empty on an
    /// event row (the `access_events` branch of the union projects NULLs).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub sql: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub sql_truncated: Option<bool>,

    /// When the action happened (a query's start, an event's original timestamp).
    pub timestamp: chrono::DateTime<chrono::Utc>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub update_type: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub user_email: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub user_name: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub wall_time_ms: Option<i64>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AuditLogPageAuditEntryDataItem {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        actor_kind: AuditActorKind,
        columns_accessed: Vec<String>,
        event_type: impl Into<String>,
        id: impl Into<String>,
        kind: AuditEntryKind,
        oauth_id: impl Into<String>,
        organization_id: uuid::Uuid,
        resources: Vec<String>,
        timestamp: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            action: None,
            actor_kind,
            allow: None,
            client_source: None,
            client_trace_tag: None,
            columns_accessed,
            completed_at: None,
            cpu_time_ms: None,
            data_dock_id: None,
            decision_count: None,
            error_code: None,
            event: None,
            event_type: event_type.into(),
            failure_message: None,
            id: id.into(),
            ingested_at: None,
            input_bytes: None,
            input_rows: None,
            kind,
            oauth_id: oauth_id.into(),
            organization_id,
            output_bytes: None,
            output_rows: None,
            peak_memory_bytes: None,
            platform_client_id: None,
            query_state: None,
            queued_time_ms: None,
            resources,
            restricted: None,
            service_account_id: None,
            service_account_name: None,
            source: None,
            sql: None,
            sql_truncated: None,
            timestamp,
            update_type: None,
            user_email: None,
            user_name: None,
            wall_time_ms: None,
            extra: serde_json::Map::new(),
        }
    }
}
