// this file is @generated
use serde::{Deserialize, Serialize};

use super::custom_metric_series_dto::CustomMetricSeriesDto;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct CustomMetricsQueryResponse {
    pub end: i64,

    pub range: String,

    pub resource_id: String,

    pub series: Vec<CustomMetricSeriesDto>,

    pub start: i64,

    pub step_seconds: i64,

    /// `true` when more series matched than the cap and the rest were dropped:
    /// aggregate (`sum by (…)`) to see them all.
    pub truncated: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CustomMetricsQueryResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        end: i64,
        range: impl Into<String>,
        resource_id: impl Into<String>,
        series: Vec<CustomMetricSeriesDto>,
        start: i64,
        step_seconds: i64,
        truncated: bool,
    ) -> Self {
        Self {
            end,
            range: range.into(),
            resource_id: resource_id.into(),
            series,
            start,
            step_seconds,
            truncated,
            extra: serde_json::Map::new(),
        }
    }
}
