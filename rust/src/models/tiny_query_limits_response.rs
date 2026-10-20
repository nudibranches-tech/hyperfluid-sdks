// this file is @generated
use serde::{Deserialize, Serialize};

/// Timeout range the execute endpoint accepts, in seconds.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct TinyQueryLimitsResponse {
    pub default_timeout_seconds: i64,

    pub max_timeout_seconds: i64,

    pub min_timeout_seconds: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TinyQueryLimitsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        default_timeout_seconds: i64,
        max_timeout_seconds: i64,
        min_timeout_seconds: i64,
    ) -> Self {
        Self {
            default_timeout_seconds,
            max_timeout_seconds,
            min_timeout_seconds,
            extra: serde_json::Map::new(),
        }
    }
}
