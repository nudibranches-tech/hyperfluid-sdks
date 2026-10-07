// this file is @generated
use serde::{Deserialize, Serialize};

use super::query_history_entry::QueryHistoryEntry;

/// One page of `GET /api/v1/tiny-query/history`. Shape mirrors
/// `SavedQueriesPage`/`PipelinesPage`.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct QueryHistoryPage {
    pub data: Vec<QueryHistoryEntry>,

    pub limit: i64,

    pub page: i64,

    pub total: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl QueryHistoryPage {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data: Vec<QueryHistoryEntry>, limit: i64, page: i64, total: i64) -> Self {
        Self {
            data,
            limit,
            page,
            total,
            extra: serde_json::Map::new(),
        }
    }
}
