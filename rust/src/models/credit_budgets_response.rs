// this file is @generated
use serde::{Deserialize, Serialize};

use super::spend_budget::SpendBudget;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct CreditBudgetsResponse {
    pub budgets: Vec<SpendBudget>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreditBudgetsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(budgets: Vec<SpendBudget>) -> Self {
        Self {
            budgets,
            extra: serde_json::Map::new(),
        }
    }
}
