// this file is @generated
use serde::{Deserialize, Serialize};

use super::{optimize_run_metrics::OptimizeRunMetrics, optimize_table_result::OptimizeTableResult};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct UpdateOptimizeRunStatusRequest {
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub duration_ms: Option<Option<i64>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub errors: Option<Option<Vec<serde_json::Value>>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub logs: Option<Option<Vec<String>>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub metrics: Option<Option<OptimizeRunMetrics>>,

    pub status: String,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub table_results: Option<Option<Vec<OptimizeTableResult>>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub tables_failed: Option<Option<i32>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub tables_processed: Option<Option<i32>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub tables_succeeded: Option<Option<i32>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateOptimizeRunStatusRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(status: impl Into<String>) -> Self {
        Self {
            duration_ms: None,
            errors: None,
            logs: None,
            metrics: None,
            status: status.into(),
            table_results: None,
            tables_failed: None,
            tables_processed: None,
            tables_succeeded: None,
            extra: serde_json::Map::new(),
        }
    }
}
