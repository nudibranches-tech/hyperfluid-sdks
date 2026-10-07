// this file is @generated
use serde::{Deserialize, Serialize};

use super::saved_query::SavedQuery;

/// One page of `GET /api/v1/tiny-query/queries`.
///
/// Shape mirrors `PipelinesPage` (`data`/`total`/`page`/`limit`) — same
/// pagination contract, different resource.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct SavedQueriesPage {
    pub data: Vec<SavedQuery>,

    /// Page size actually served.
    pub limit: i64,

    /// Zero-based page index actually served.
    pub page: i64,

    /// Total rows matching the filters, ignoring `page`/`limit` — for the
    /// caller to compute page count.
    pub total: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SavedQueriesPage {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data: Vec<SavedQuery>, limit: i64, page: i64, total: i64) -> Self {
        Self {
            data,
            limit,
            page,
            total,
            extra: serde_json::Map::new(),
        }
    }
}
