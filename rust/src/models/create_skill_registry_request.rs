// this file is @generated
use serde::{Deserialize, Serialize};

use super::create_skill_request::CreateSkillRequest;

/// Create a harbor registry, optionally with its first skills in the same call.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateSkillRegistryRequest {
    /// Pre-check this registry in the workstation create wizard.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub auto_attach: Option<bool>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub display_name: Option<String>,

    /// Slug: `[a-z0-9][a-z0-9-]*`, at most 63 characters, and never containing
    /// `--` (that pair separates registry from skill in the in-pod directory
    /// name, so it must not appear inside either half).
    pub name: String,

    /// `REGISTRY.md` content.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub root_doc: Option<String>,

    /// Skills created together with the registry. A registry with only a root
    /// doc is valid, so this may be empty.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub skills: Option<Vec<CreateSkillRequest>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateSkillRegistryRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>) -> Self {
        Self {
            auto_attach: None,
            description: None,
            display_name: None,
            name: name.into(),
            root_doc: None,
            skills: None,
            extra: serde_json::Map::new(),
        }
    }
}
