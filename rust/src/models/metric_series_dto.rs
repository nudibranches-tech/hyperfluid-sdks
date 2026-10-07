// this file is @generated
use serde::{Deserialize, Serialize};

use super::metric_point_dto::MetricPointDto;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct MetricSeriesDto {
    pub label: String,

    pub points: Vec<MetricPointDto>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl MetricSeriesDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(label: impl Into<String>, points: Vec<MetricPointDto>) -> Self {
        Self {
            label: label.into(),
            points,
            extra: serde_json::Map::new(),
        }
    }
}
