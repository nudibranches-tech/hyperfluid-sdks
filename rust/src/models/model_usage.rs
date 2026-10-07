// this file is @generated
use serde::{Deserialize, Serialize};

/// Token totals grouped by model.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ModelUsage {
    pub input_tokens: i64,

    pub model: String,

    pub output_tokens: i64,

    pub request_count: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ModelUsage {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        input_tokens: i64,
        model: impl Into<String>,
        output_tokens: i64,
        request_count: i64,
    ) -> Self {
        Self {
            input_tokens,
            model: model.into(),
            output_tokens,
            request_count,
            extra: serde_json::Map::new(),
        }
    }
}
