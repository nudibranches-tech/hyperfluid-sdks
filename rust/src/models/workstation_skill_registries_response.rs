// this file is @generated
use serde::{Deserialize, Serialize};

use super::skill_registry_ref_dto::SkillRegistryRefDto;

/// A workstation's attached registries, as read back from its CR.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct WorkstationSkillRegistriesResponse {
    pub skill_registries: Vec<SkillRegistryRefDto>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl WorkstationSkillRegistriesResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(skill_registries: Vec<SkillRegistryRefDto>) -> Self {
        Self {
            skill_registries,
            extra: serde_json::Map::new(),
        }
    }
}
