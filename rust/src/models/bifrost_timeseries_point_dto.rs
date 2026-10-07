// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct BifrostTimeseriesPointDto {
    pub protocol: String,

    pub ts: i64,

    pub value: f64,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BifrostTimeseriesPointDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(protocol: impl Into<String>, ts: i64, value: f64) -> Self {
        Self {
            protocol: protocol.into(),
            ts,
            value,
            extra: serde_json::Map::new(),
        }
    }
}
