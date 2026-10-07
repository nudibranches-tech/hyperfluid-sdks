// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AtlasAssistantSource {
    pub document_id: String,

    pub excerpt: String,

    pub section_id: String,

    pub title: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AtlasAssistantSource {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        document_id: impl Into<String>,
        excerpt: impl Into<String>,
        section_id: impl Into<String>,
        title: impl Into<String>,
    ) -> Self {
        Self {
            document_id: document_id.into(),
            excerpt: excerpt.into(),
            section_id: section_id.into(),
            title: title.into(),
            extra: serde_json::Map::new(),
        }
    }
}
