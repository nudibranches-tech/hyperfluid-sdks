// this file is @generated
use serde::{Deserialize, Serialize};

/// One skill of a registry, with its markdown body.
///
/// `content` is the body **only**: the YAML front matter (including the skill's
/// `name` and `description`) is composed by the operator when it renders the
/// file into the workstation, so a body that starts with `---` is rejected on
/// write.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct SkillResponse {
    pub content: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub created_at: Option<chrono::DateTime<chrono::Utc>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    /// `null` for a skill of a platform registry — it has no row.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub id: Option<uuid::Uuid>,

    pub name: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub updated_at: Option<chrono::DateTime<chrono::Utc>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SkillResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(content: impl Into<String>, name: impl Into<String>) -> Self {
        Self {
            content: content.into(),
            created_at: None,
            description: None,
            id: None,
            name: name.into(),
            updated_at: None,
            extra: serde_json::Map::new(),
        }
    }
}
