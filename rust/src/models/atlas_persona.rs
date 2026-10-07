// this file is @generated
use serde::{Deserialize, Serialize};

use super::atlas_localized_text::AtlasLocalizedText;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AtlasPersona {
    pub id: String,

    pub label: AtlasLocalizedText,

    pub summary: AtlasLocalizedText,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AtlasPersona {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        id: impl Into<String>,
        label: AtlasLocalizedText,
        summary: AtlasLocalizedText,
    ) -> Self {
        Self {
            id: id.into(),
            label,
            summary,
            extra: serde_json::Map::new(),
        }
    }
}
