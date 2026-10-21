// this file is @generated
use serde::{Deserialize, Serialize};

/// Add a skill to a registry.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateSkillRequest {
    /// Markdown body, without YAML front matter.
    pub content: String,

    /// One-line summary. The operator puts it in the rendered front matter, so
    /// it is what an agent reads when deciding whether to load the skill.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    /// Slug, same rules as a registry name.
    pub name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateSkillRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(content: impl Into<String>, name: impl Into<String>) -> Self {
        Self {
            content: content.into(),
            description: None,
            name: name.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `description`.
    #[must_use]
    pub fn description(mut self, description: impl Into<String>) -> Self {
        self.description = Some(description.into());
        self
    }
}
