// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AtlasSearchResult {
    pub doc_id: String,

    pub excerpt: String,

    pub kind: String,

    pub locale: String,

    pub score: i32,

    pub section_id: String,

    pub summary: String,

    pub title: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AtlasSearchResult {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        doc_id: impl Into<String>,
        excerpt: impl Into<String>,
        kind: impl Into<String>,
        locale: impl Into<String>,
        score: i32,
        section_id: impl Into<String>,
        summary: impl Into<String>,
        title: impl Into<String>,
    ) -> Self {
        Self {
            doc_id: doc_id.into(),
            excerpt: excerpt.into(),
            kind: kind.into(),
            locale: locale.into(),
            score,
            section_id: section_id.into(),
            summary: summary.into(),
            title: title.into(),
            extra: serde_json::Map::new(),
        }
    }
}
