// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct MetricPointDto {
    pub ts: i64,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub value: Option<f64>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl MetricPointDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(ts: i64) -> Self {
        Self {
            ts,
            value: None,
            extra: serde_json::Map::new(),
        }
    }
}
