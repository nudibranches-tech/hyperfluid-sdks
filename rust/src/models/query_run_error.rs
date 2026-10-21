// this file is @generated
use serde::{Deserialize, Serialize};

/// Why a run failed: the status and message `POST /api/v1/tiny-query/execute`
/// would have answered with.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct QueryRunError {
    pub message: String,

    pub status: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl QueryRunError {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(message: impl Into<String>, status: i32) -> Self {
        Self {
            message: message.into(),
            status,
            extra: serde_json::Map::new(),
        }
    }
}
