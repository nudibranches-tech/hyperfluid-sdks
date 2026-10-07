// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AnalyticsTrendPoint {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub avg_execution_time_ms: Option<f64>,

    pub bucket: chrono::DateTime<chrono::Utc>,

    pub failed_count: i64,

    pub query_count: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AnalyticsTrendPoint {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(bucket: chrono::DateTime<chrono::Utc>, failed_count: i64, query_count: i64) -> Self {
        Self {
            avg_execution_time_ms: None,
            bucket,
            failed_count,
            query_count,
            extra: serde_json::Map::new(),
        }
    }
}
