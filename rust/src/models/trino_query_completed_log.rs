// this file is @generated
use serde::{Deserialize, Serialize};

/// A query-completion event, distilled from Trino's `QueryCompletedEvent`.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct TrinoQueryCompletedLog {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub client_source: Option<String>,

    /// The `hf_trace:` tag the submitting Hyperfluid client put in the
    /// statement — tinyQuery's history entry id, or Bifrost's access-event
    /// `query_id` — so the audit trace joins back to that client's own record.
    /// Absent for any other client (`trino-cli`, a JDBC driver, …).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub client_trace_tag: Option<String>,

    /// `catalog.schema.table.column`, from `metadata.tables[].columns[]`.
    pub columns_accessed: Vec<String>,

    pub completed_at: chrono::DateTime<chrono::Utc>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub cpu_time_ms: Option<i64>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    /// The console DB data-dock id — resolved from the URL path by the
    /// handler, NEVER trusted from the body (Trino has no notion of it).
    pub data_dock_id: uuid::Uuid,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub error_code: Option<String>,

    /// The Trino event, hygiene-stripped (huge plan/operator-summary/GC-stats
    /// fields removed, warnings collapsed to `{code, message}`) but otherwise
    /// verbatim.
    pub event: std::collections::HashMap<String, serde_json::Value>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub failure_message: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub input_bytes: Option<i64>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub input_rows: Option<i64>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub output_bytes: Option<i64>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub output_rows: Option<i64>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub peak_memory_bytes: Option<i64>,

    pub query_id: String,

    /// `FINISHED` / `FAILED` (Trino's `QueryState` enum, passed through verbatim).
    pub query_state: String,

    /// Trino's `QueryType` (`SELECT`, `INSERT`, `DATA_DEFINITION`, …) from
    /// `context.queryType`; absent on rows ingested before it was distilled.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub query_type: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub queued_time_ms: Option<i64>,

    /// Always present: `metadata.query` is mandatory (see
    /// [`build_trino_query_completed_log`]), just possibly capped. The
    /// `/* hf_trace:… */` comment Hyperfluid's own clients attach is peeled
    /// off into [`Self::client_trace_tag`] first, so this is the statement as
    /// the caller wrote it.
    pub sql: String,

    /// [`hf_lib_query_engine::sql_fingerprint::sql_fingerprint_hash`] of the
    /// tag-stripped statement: literals and whitespace collapsed, then hashed,
    /// so re-runs of one dashboard query share a value to group on.
    pub sql_fingerprint: String,

    pub sql_truncated: bool,

    pub tables_touched: Vec<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub update_type: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub wall_time_ms: Option<i64>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TrinoQueryCompletedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        columns_accessed: Vec<String>,
        completed_at: chrono::DateTime<chrono::Utc>,
        created_at: chrono::DateTime<chrono::Utc>,
        data_dock_id: uuid::Uuid,
        event: std::collections::HashMap<String, serde_json::Value>,
        query_id: impl Into<String>,
        query_state: impl Into<String>,
        sql: impl Into<String>,
        sql_fingerprint: impl Into<String>,
        sql_truncated: bool,
        tables_touched: Vec<String>,
    ) -> Self {
        Self {
            client_source: None,
            client_trace_tag: None,
            columns_accessed,
            completed_at,
            cpu_time_ms: None,
            created_at,
            data_dock_id,
            error_code: None,
            event,
            failure_message: None,
            input_bytes: None,
            input_rows: None,
            output_bytes: None,
            output_rows: None,
            peak_memory_bytes: None,
            query_id: query_id.into(),
            query_state: query_state.into(),
            query_type: None,
            queued_time_ms: None,
            sql: sql.into(),
            sql_fingerprint: sql_fingerprint.into(),
            sql_truncated,
            tables_touched,
            update_type: None,
            wall_time_ms: None,
            extra: serde_json::Map::new(),
        }
    }
}
