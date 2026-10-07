// this file is @generated
use serde::{Deserialize, Serialize};

use super::skill_registry_ref_dto::SkillRegistryRefDto;

/// Replace a workstation's attached registries.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct UpdateWorkstationSkillRegistriesRequest {
    /// The complete new list — this is a replace, not a merge, so an empty list
    /// detaches everything. Capped at
    /// `MAX_SKILL_REGISTRIES_PER_WORKSTATION`.
    pub skill_registries: Vec<SkillRegistryRefDto>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateWorkstationSkillRegistriesRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(skill_registries: Vec<SkillRegistryRefDto>) -> Self {
        Self {
            skill_registries,
            extra: serde_json::Map::new(),
        }
    }
}
