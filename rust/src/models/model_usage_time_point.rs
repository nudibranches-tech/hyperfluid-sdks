// this file is @generated
use serde::{Deserialize, Serialize};

/// One point of the consumption-over-time series, for a single model.
///
/// `ts` is the bucket timestamp (unix secs) — the hour start for the History
/// rollup, the step end for Realtime. A bucket carries one point per model that
/// saw traffic, so the chart can draw a series per model; a model with no usage
/// in a bucket is simply absent from it.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ModelUsageTimePoint {
    pub input_tokens: i64,

    pub model: String,

    pub output_tokens: i64,

    pub ts: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ModelUsageTimePoint {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(input_tokens: i64, model: impl Into<String>, output_tokens: i64, ts: i64) -> Self {
        Self {
            input_tokens,
            model: model.into(),
            output_tokens,
            ts,
            extra: serde_json::Map::new(),
        }
    }
}
