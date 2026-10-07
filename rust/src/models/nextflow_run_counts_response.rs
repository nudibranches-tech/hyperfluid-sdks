// this file is @generated
use serde::{Deserialize, Serialize};

/// Aggregate run counts on a `NextflowResponse` - always from the same
/// `LEFT JOIN`/subquery the row itself came from, never a follow-up query.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct NextflowRunCountsResponse {
    /// Runs in `Pending` or `Running`.
    pub active: i64,

    pub total: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl NextflowRunCountsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(active: i64, total: i64) -> Self {
        Self {
            active,
            total,
            extra: serde_json::Map::new(),
        }
    }
}
