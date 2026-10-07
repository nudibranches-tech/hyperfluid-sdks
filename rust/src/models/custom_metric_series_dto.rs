// this file is @generated
use serde::{Deserialize, Serialize};

use super::metric_point_dto::MetricPointDto;

/// One series of a custom-metrics query: a panel series (`label` + `points`)
/// plus the labels the store returned, for the legend.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct CustomMetricSeriesDto {
    /// Legend text, without the platform's own scope labels.
    pub label: String,

    /// Every label of the series (`__name__` included when present).
    pub labels: std::collections::HashMap<String, String>,

    pub points: Vec<MetricPointDto>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CustomMetricSeriesDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        label: impl Into<String>,
        labels: std::collections::HashMap<String, String>,
        points: Vec<MetricPointDto>,
    ) -> Self {
        Self {
            label: label.into(),
            labels,
            points,
            extra: serde_json::Map::new(),
        }
    }
}
