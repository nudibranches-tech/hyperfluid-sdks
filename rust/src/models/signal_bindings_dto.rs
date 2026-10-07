// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct SignalBindingsDto {
    pub channel_ids: Vec<uuid::Uuid>,

    pub signal: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SignalBindingsDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(channel_ids: Vec<uuid::Uuid>, signal: impl Into<String>) -> Self {
        Self {
            channel_ids,
            signal: signal.into(),
            extra: serde_json::Map::new(),
        }
    }
}
