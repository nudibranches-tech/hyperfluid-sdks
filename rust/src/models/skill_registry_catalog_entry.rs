// this file is @generated
use serde::{Deserialize, Serialize};

use super::skill_registry_scope_dto::SkillRegistryScopeDto;

/// One catalog row: everything the picker needs, no skill bodies.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct SkillRegistryCatalogEntry {
    pub auto_attach: bool,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub display_name: Option<String>,

    /// Whether the registry ships a `REGISTRY.md`.
    pub has_root_doc: bool,

    /// `null` for a platform registry.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub id: Option<uuid::Uuid>,

    /// The value to put in a workstation's `skill_registries[].name`.
    pub name: String,

    pub read_only: bool,

    pub revision: i64,

    pub scope: SkillRegistryScopeDto,

    pub skill_count: i64,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub updated_at: Option<chrono::DateTime<chrono::Utc>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SkillRegistryCatalogEntry {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        auto_attach: bool,
        has_root_doc: bool,
        name: impl Into<String>,
        read_only: bool,
        revision: i64,
        scope: SkillRegistryScopeDto,
        skill_count: i64,
    ) -> Self {
        Self {
            auto_attach,
            description: None,
            display_name: None,
            has_root_doc,
            id: None,
            name: name.into(),
            read_only,
            revision,
            scope,
            skill_count,
            updated_at: None,
            extra: serde_json::Map::new(),
        }
    }
}
