// this file is @generated
use serde::{Deserialize, Serialize};

use super::skill_registry_scope_dto::SkillRegistryScopeDto;

/// A registry a workstation attaches, by name + scope. The wire field on
/// `DevWorkstation.spec` is snake_case `skill_registries`; this is one element
/// of it.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct SkillRegistryRefDto {
    /// Registry name (the CR name, and the directory it is mounted at inside the
    /// pod: `/run/skills/<name>`).
    pub name: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub scope: Option<SkillRegistryScopeDto>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SkillRegistryRefDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>) -> Self {
        Self {
            name: name.into(),
            scope: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `scope`.
    #[must_use]
    pub fn scope(mut self, scope: impl Into<SkillRegistryScopeDto>) -> Self {
        self.scope = Some(scope.into());
        self
    }
}
