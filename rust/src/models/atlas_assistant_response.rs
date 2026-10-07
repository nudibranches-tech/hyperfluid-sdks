// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    atlas_assistant_source::AtlasAssistantSource, atlas_assistant_status::AtlasAssistantStatus,
};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AtlasAssistantResponse {
    pub answer: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub model: Option<String>,

    pub sources: Vec<AtlasAssistantSource>,

    pub status: AtlasAssistantStatus,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AtlasAssistantResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        answer: impl Into<String>,
        sources: Vec<AtlasAssistantSource>,
        status: AtlasAssistantStatus,
    ) -> Self {
        Self {
            answer: answer.into(),
            model: None,
            sources,
            status,
            extra: serde_json::Map::new(),
        }
    }
}
