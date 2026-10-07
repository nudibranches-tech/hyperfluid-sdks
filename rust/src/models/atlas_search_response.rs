// this file is @generated
use serde::{Deserialize, Serialize};

use super::atlas_search_result::AtlasSearchResult;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AtlasSearchResponse {
    /// False when organization procedures could not be loaded; official results remain usable.
    pub organization_content_available: bool,

    pub query: String,

    pub results: Vec<AtlasSearchResult>,

    pub total: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AtlasSearchResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        organization_content_available: bool,
        query: impl Into<String>,
        results: Vec<AtlasSearchResult>,
        total: i64,
    ) -> Self {
        Self {
            organization_content_available,
            query: query.into(),
            results,
            total,
            extra: serde_json::Map::new(),
        }
    }
}
