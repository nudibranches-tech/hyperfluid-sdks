// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct DataDockSearchResultItem {
    /// The matching record (columns as indexed).
    pub record: serde_json::Value,

    /// Fused relevance score (higher = more relevant).
    pub score: f32,

    /// Which search legs contributed (e.g. ["fts", "vector"]).
    pub sources: Vec<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DataDockSearchResultItem {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(record: serde_json::Value, score: f32, sources: Vec<String>) -> Self {
        Self {
            record,
            score,
            sources,
            extra: serde_json::Map::new(),
        }
    }
}
