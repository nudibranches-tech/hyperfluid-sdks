// this file is @generated
use serde::{Deserialize, Serialize};

use super::analytics_trend_point::AnalyticsTrendPoint;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AnalyticsTrends {
    pub granularity: String,

    pub points: Vec<AnalyticsTrendPoint>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AnalyticsTrends {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(granularity: impl Into<String>, points: Vec<AnalyticsTrendPoint>) -> Self {
        Self {
            granularity: granularity.into(),
            points,
            extra: serde_json::Map::new(),
        }
    }
}
