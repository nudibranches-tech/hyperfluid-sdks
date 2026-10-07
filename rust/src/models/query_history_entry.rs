// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct QueryHistoryEntry {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub analysis_time_ms: Option<i64>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub bytes_scanned: Option<i64>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub cpu_time_ms: Option<i64>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub data_dock_id: uuid::Uuid,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub error_message: Option<String>,

    /// The service account whose token actually executed this run, and which
    /// Trino/OPA therefore authorized it as.
    ///
    /// Distinct from `user_id`, which is who the run is attributed to. For an
    /// interactive run they are the same person and this is `None`. For a
    /// scheduled run they differ by design (see ADR-0041): the query belongs
    /// to its author, but it reads the data as the account assigned to it.
    /// Recorded per run rather than derived from the schedule, because a
    /// schedule's account can be reassigned and the audit question is about
    /// the identity that held the token at run time.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub executed_as_service_account_id: Option<uuid::Uuid>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub execution_time_ms: Option<i64>,

    pub id: uuid::Uuid,

    pub organization_id: uuid::Uuid,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub output_bytes: Option<i64>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub output_rows: Option<i64>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub peak_memory_bytes: Option<i64>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub physical_input_bytes: Option<i64>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub physical_input_rows: Option<i64>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub planning_time_ms: Option<i64>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub queued_time_ms: Option<i64>,

    /// The run's actual output — `{columns, rows, total_rows, truncated}` —
    /// populated only for scheduled runs (`scheduled_query_id.is_some()`),
    /// capped to `MAX_STORED_RESULT_ROWS`. `None` on every row returned by
    /// `list()` (kept out of that query to stay light for the interactive
    /// History tab); only a single-entry fetch selects it.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub result_data: Option<serde_json::Value>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub rows_returned: Option<i64>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub saved_query_id: Option<uuid::Uuid>,

    /// Set when a scheduler triggered this run, to the id of the saved query
    /// whose `schedule` came due — `saved_query_id` alone cannot tell a
    /// scheduled run from a user clicking Run on the same saved query.
    ///
    /// Reserved by the original SQL Runner design (PRD-001), which modelled a
    /// scheduled query as its own entity. A schedule is a property of a saved
    /// query instead, so this now points at that saved query rather than at a
    /// separate row. Populated whenever a run is schedule-triggered — the
    /// cron poller or an on-demand `run_saved_query` call — and `None` for
    /// ordinary interactive runs.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub scheduled_query_id: Option<uuid::Uuid>,

    pub sql_text: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub statement_type: Option<String>,

    pub status: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub trino_query_id: Option<String>,

    pub user_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl QueryHistoryEntry {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        data_dock_id: uuid::Uuid,
        id: uuid::Uuid,
        organization_id: uuid::Uuid,
        sql_text: impl Into<String>,
        status: impl Into<String>,
        user_id: uuid::Uuid,
    ) -> Self {
        Self {
            analysis_time_ms: None,
            bytes_scanned: None,
            cpu_time_ms: None,
            created_at,
            data_dock_id,
            error_message: None,
            executed_as_service_account_id: None,
            execution_time_ms: None,
            id,
            organization_id,
            output_bytes: None,
            output_rows: None,
            peak_memory_bytes: None,
            physical_input_bytes: None,
            physical_input_rows: None,
            planning_time_ms: None,
            queued_time_ms: None,
            result_data: None,
            rows_returned: None,
            saved_query_id: None,
            scheduled_query_id: None,
            sql_text: sql_text.into(),
            statement_type: None,
            status: status.into(),
            trino_query_id: None,
            user_id,
            extra: serde_json::Map::new(),
        }
    }
}
