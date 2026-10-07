// this file is @generated
use serde::{Deserialize, Serialize};

/// Metric names an app exposes on its own `spec.metrics` endpoint.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct CustomMetricNamesResponse {
    /// Names with at least one sample in the range, sorted.
    pub names: Vec<String>,

    pub range: String,

    pub resource_id: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CustomMetricNamesResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        names: Vec<String>,
        range: impl Into<String>,
        resource_id: impl Into<String>,
    ) -> Self {
        Self {
            names,
            range: range.into(),
            resource_id: resource_id.into(),
            extra: serde_json::Map::new(),
        }
    }
}
