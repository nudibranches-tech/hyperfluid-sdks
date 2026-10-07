// this file is @generated
use serde::{Deserialize, Serialize};

/// Aggregate token totals for a query window.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct UsageSummary {
    pub input_tokens: i64,

    pub output_tokens: i64,

    pub request_count: i64,

    pub total_tokens: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UsageSummary {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        input_tokens: i64,
        output_tokens: i64,
        request_count: i64,
        total_tokens: i64,
    ) -> Self {
        Self {
            input_tokens,
            output_tokens,
            request_count,
            total_tokens,
            extra: serde_json::Map::new(),
        }
    }
}
