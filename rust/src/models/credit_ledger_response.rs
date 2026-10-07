// this file is @generated
use serde::{Deserialize, Serialize};

use super::credit_ledger_line::CreditLedgerLine;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct CreditLedgerResponse {
    pub lines: Vec<CreditLedgerLine>,

    pub total: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreditLedgerResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(lines: Vec<CreditLedgerLine>, total: i64) -> Self {
        Self {
            lines,
            total,
            extra: serde_json::Map::new(),
        }
    }
}
