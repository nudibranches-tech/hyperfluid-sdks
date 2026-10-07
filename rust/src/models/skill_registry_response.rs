// this file is @generated
use serde::{Deserialize, Serialize};

use super::{skill_registry_scope_dto::SkillRegistryScopeDto, skill_response::SkillResponse};

/// A registry with all of its skills — the editor's payload.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct SkillRegistryResponse {
    /// Console policy: the create wizard pre-checks this registry. Always
    /// `false` for a platform registry other than the stock essentials one,
    /// which the wizard pre-checks by name.
    pub auto_attach: bool,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub created_at: Option<chrono::DateTime<chrono::Utc>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub display_name: Option<String>,

    /// `null` for a platform registry (no DB row; address it by `name`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub id: Option<uuid::Uuid>,

    /// Slug. Immutable once created: it is the CR name and the in-pod mount
    /// directory, so renaming would move every attached workstation's path.
    pub name: String,

    /// `true` for platform registries: they are installed by the chart and no
    /// console call can change them.
    pub read_only: bool,

    /// Bumped on every mutation; stamped onto the projected CR so the operator
    /// can tell a real change from a re-apply.
    pub revision: i64,

    /// `REGISTRY.md` — registry-level instructions merged into the agent's
    /// system context.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub root_doc: Option<String>,

    pub scope: SkillRegistryScopeDto,

    pub skills: Vec<SkillResponse>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub updated_at: Option<chrono::DateTime<chrono::Utc>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SkillRegistryResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        auto_attach: bool,
        name: impl Into<String>,
        read_only: bool,
        revision: i64,
        scope: SkillRegistryScopeDto,
        skills: Vec<SkillResponse>,
    ) -> Self {
        Self {
            auto_attach,
            created_at: None,
            description: None,
            display_name: None,
            id: None,
            name: name.into(),
            read_only,
            revision,
            root_doc: None,
            scope,
            skills,
            updated_at: None,
            extra: serde_json::Map::new(),
        }
    }
}
