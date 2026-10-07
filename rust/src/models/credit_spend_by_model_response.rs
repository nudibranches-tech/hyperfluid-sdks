// this file is @generated
use serde::{Deserialize, Serialize};

use super::credit_spend_by_model::CreditSpendByModel;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct CreditSpendByModelResponse {
    pub models: Vec<CreditSpendByModel>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreditSpendByModelResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(models: Vec<CreditSpendByModel>) -> Self {
        Self {
            models,
            extra: serde_json::Map::new(),
        }
    }
}
