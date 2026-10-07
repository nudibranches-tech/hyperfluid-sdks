// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct RefreshDataDocksResponse {
    pub message: String,

    pub refreshed_count: i32,

    pub total_count: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RefreshDataDocksResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(message: impl Into<String>, refreshed_count: i32, total_count: i32) -> Self {
        Self {
            message: message.into(),
            refreshed_count,
            total_count,
            extra: serde_json::Map::new(),
        }
    }
}
