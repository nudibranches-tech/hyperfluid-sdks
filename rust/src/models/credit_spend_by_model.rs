// this file is @generated
use serde::{Deserialize, Serialize};

/// Consumption grouped by model, for the credits panel.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct CreditSpendByModel {
    pub calls: i64,

    pub model_id: String,

    pub spent_micro_credits: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreditSpendByModel {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(calls: i64, model_id: impl Into<String>, spent_micro_credits: i64) -> Self {
        Self {
            calls,
            model_id: model_id.into(),
            spent_micro_credits,
            extra: serde_json::Map::new(),
        }
    }
}
