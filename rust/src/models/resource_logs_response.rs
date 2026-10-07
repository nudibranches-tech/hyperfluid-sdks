// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    histogram_bucket_dto::HistogramBucketDto, log_entry_dto::LogEntryDto,
    log_source_dto::LogSourceDto, metrics_range::MetricsRange,
};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ResourceLogsResponse {
    pub end: i64,

    /// Log entries, newest first.
    pub entries: Vec<LogEntryDto>,

    /// Volume-over-time histogram buckets, ascending by time — for the bar
    /// chart above the entries. Reflects the active search/level/pod/container
    /// filters and the query window. Best-effort: empty when the facet query
    /// returned nothing or failed.
    pub histogram: Vec<HistogramBucketDto>,

    /// Effective (clamped) entry cap applied to this query.
    pub limit: i32,

    pub range: MetricsRange,

    pub resource_id: String,

    pub resource_type: String,

    /// Distinct (pod, container) sources present in scope, most active first —
    /// for the UI source filter. Best-effort: empty when the facet query
    /// returned nothing or failed.
    pub sources: Vec<LogSourceDto>,

    pub start: i64,

    /// True when the backend returned `limit` entries — older matching
    /// entries likely exist beyond the cap.
    pub truncated: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ResourceLogsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        end: i64,
        entries: Vec<LogEntryDto>,
        histogram: Vec<HistogramBucketDto>,
        limit: i32,
        range: MetricsRange,
        resource_id: impl Into<String>,
        resource_type: impl Into<String>,
        sources: Vec<LogSourceDto>,
        start: i64,
        truncated: bool,
    ) -> Self {
        Self {
            end,
            entries,
            histogram,
            limit,
            range,
            resource_id: resource_id.into(),
            resource_type: resource_type.into(),
            sources,
            start,
            truncated,
            extra: serde_json::Map::new(),
        }
    }
}
