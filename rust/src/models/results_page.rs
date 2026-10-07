// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ResultsPage {
    pub has_more: bool,

    pub rows: Vec<Vec<serde_json::Value>>,

    pub total_rows: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ResultsPage {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(has_more: bool, rows: Vec<Vec<serde_json::Value>>, total_rows: i64) -> Self {
        Self {
            has_more,
            rows,
            total_rows,
            extra: serde_json::Map::new(),
        }
    }
}
