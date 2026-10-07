// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct IcebergOptimizeRun {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub completed_at: Option<chrono::DateTime<chrono::Utc>>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    /// Wall-clock duration measured by the runner.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub duration_ms: Option<i64>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub error_details: Option<serde_json::Value>,

    /// Set when the terminal status did not come from the runner itself (today:
    /// the stuck-run reaper).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub finished_reason: Option<String>,

    pub id: uuid::Uuid,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub job_name: Option<String>,

    /// Raw log lines the runner reported, newest last. The pod's full output
    /// lives in the log store and is read through the run's `/logs` route;
    /// this is the summary the runner chose to persist.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub log_output: Option<String>,

    /// Run-level outcome totals — see [`OptimizeRunMetrics`].
    #[serde(skip_serializing_if = "Option::is_none")]
    pub metrics: Option<serde_json::Value>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub namespace: Option<String>,

    pub optimize_config_id: uuid::Uuid,

    /// Pod that executed the run, as it reported itself. Scopes the log query;
    /// `None` means the run never got far enough to register.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub pod_name: Option<String>,

    pub started_at: chrono::DateTime<chrono::Utc>,

    pub status: String,

    /// Per-table results — see [`OptimizeTableResult`].
    #[serde(skip_serializing_if = "Option::is_none")]
    pub table_results: Option<serde_json::Value>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub tables_failed: Option<i32>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub tables_processed: Option<i32>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub tables_succeeded: Option<i32>,

    /// `scheduled` or `manual`.
    pub trigger_source: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl IcebergOptimizeRun {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        id: uuid::Uuid,
        optimize_config_id: uuid::Uuid,
        started_at: chrono::DateTime<chrono::Utc>,
        status: impl Into<String>,
        trigger_source: impl Into<String>,
    ) -> Self {
        Self {
            completed_at: None,
            created_at,
            duration_ms: None,
            error_details: None,
            finished_reason: None,
            id,
            job_name: None,
            log_output: None,
            metrics: None,
            namespace: None,
            optimize_config_id,
            pod_name: None,
            started_at,
            status: status.into(),
            table_results: None,
            tables_failed: None,
            tables_processed: None,
            tables_succeeded: None,
            trigger_source: trigger_source.into(),
            extra: serde_json::Map::new(),
        }
    }
}
