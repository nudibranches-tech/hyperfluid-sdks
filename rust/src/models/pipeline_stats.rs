// this file is @generated
use serde::{Deserialize, Serialize};

/// Aggregated statistics for a pipeline, derived from its run history.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct PipelineStats {
    pub completed_runs: i64,

    pub failed_runs: i64,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub last_run_at: Option<String>,

    pub total_failures: i64,

    pub total_runs: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PipelineStats {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        completed_runs: i64,
        failed_runs: i64,
        total_failures: i64,
        total_runs: i64,
    ) -> Self {
        Self {
            completed_runs,
            failed_runs,
            last_run_at: None,
            total_failures,
            total_runs,
            extra: serde_json::Map::new(),
        }
    }
}
