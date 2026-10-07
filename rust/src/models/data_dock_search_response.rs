// this file is @generated
use serde::{Deserialize, Serialize};

use super::data_dock_search_result_item::DataDockSearchResultItem;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct DataDockSearchResponse {
    pub results: Vec<DataDockSearchResultItem>,

    pub took_ms: i64,

    pub total: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DataDockSearchResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(results: Vec<DataDockSearchResultItem>, took_ms: i64, total: i64) -> Self {
        Self {
            results,
            took_ms,
            total,
            extra: serde_json::Map::new(),
        }
    }
}
