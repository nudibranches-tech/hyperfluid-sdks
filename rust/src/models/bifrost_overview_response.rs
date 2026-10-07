// this file is @generated
use serde::{Deserialize, Serialize};

use super::metrics_range::MetricsRange;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct BifrostOverviewResponse {
    pub distinct_principals: i64,

    pub distinct_tables: i64,

    pub end: i64,

    pub error_rate: f64,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub p50_duration_ms: Option<f64>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub p95_duration_ms: Option<f64>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub p99_duration_ms: Option<f64>,

    pub range: MetricsRange,

    pub start: i64,

    /// `None` under the same empty-window rule as `total_rows`; also honestly
    /// PARTIAL by construction — `bytes_scanned` is Trino-only (ADR-0022:
    /// null on graphql/fts/vector paths), so a non-`None` value still
    /// undercounts non-Trino consumption.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub total_bytes: Option<i64>,

    pub total_queries: i64,

    /// `None` when the window has zero matching events.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub total_rows: Option<i64>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BifrostOverviewResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        distinct_principals: i64,
        distinct_tables: i64,
        end: i64,
        error_rate: f64,
        range: MetricsRange,
        start: i64,
        total_queries: i64,
    ) -> Self {
        Self {
            distinct_principals,
            distinct_tables,
            end,
            error_rate,
            p50_duration_ms: None,
            p95_duration_ms: None,
            p99_duration_ms: None,
            range,
            start,
            total_bytes: None,
            total_queries,
            total_rows: None,
            extra: serde_json::Map::new(),
        }
    }
}
