// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AnalyticsSummary {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub avg_execution_time_ms: Option<f64>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub avg_peak_memory_bytes: Option<f64>,

    pub failed_queries: i64,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub p95_execution_time_ms: Option<f64>,

    pub success_rate: f64,

    pub successful_queries: i64,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub total_bytes_scanned: Option<i64>,

    pub total_queries: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AnalyticsSummary {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        failed_queries: i64,
        success_rate: f64,
        successful_queries: i64,
        total_queries: i64,
    ) -> Self {
        Self {
            avg_execution_time_ms: None,
            avg_peak_memory_bytes: None,
            failed_queries,
            p95_execution_time_ms: None,
            success_rate,
            successful_queries,
            total_bytes_scanned: None,
            total_queries,
            extra: serde_json::Map::new(),
        }
    }
}
