// this file is @generated
use serde::{Deserialize, Serialize};

use super::metric_panel_dto::MetricPanelDto;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ResourceMetricsResponse {
    pub end: i64,

    pub panels: Vec<MetricPanelDto>,

    pub range: String,

    pub resource_id: String,

    pub resource_type: String,

    pub start: i64,

    pub step_seconds: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ResourceMetricsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        end: i64,
        panels: Vec<MetricPanelDto>,
        range: impl Into<String>,
        resource_id: impl Into<String>,
        resource_type: impl Into<String>,
        start: i64,
        step_seconds: i64,
    ) -> Self {
        Self {
            end,
            panels,
            range: range.into(),
            resource_id: resource_id.into(),
            resource_type: resource_type.into(),
            start,
            step_seconds,
            extra: serde_json::Map::new(),
        }
    }
}
