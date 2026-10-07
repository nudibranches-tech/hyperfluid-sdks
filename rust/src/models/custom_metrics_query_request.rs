// this file is @generated
use serde::{Deserialize, Serialize};

use super::metrics_range::MetricsRange;

/// Body of a custom-metrics query.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CustomMetricsQueryRequest {
    /// A PromQL expression, at most 2000 characters. Every series selector in
    /// it is confined, server-side, to this app's own series.
    pub query: String,

    pub range: MetricsRange,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CustomMetricsQueryRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(query: impl Into<String>, range: MetricsRange) -> Self {
        Self {
            query: query.into(),
            range,
            extra: serde_json::Map::new(),
        }
    }
}
