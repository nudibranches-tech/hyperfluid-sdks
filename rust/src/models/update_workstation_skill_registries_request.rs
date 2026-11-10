// this file is @generated
use super::skill_registry_ref_dto::SkillRegistryRefDto;

/// Replace a workstation's attached registries.
#[derive(Clone, Debug, PartialEq)]
pub struct UpdateWorkstationSkillRegistriesRequest {
    /// The complete new list — this is a replace, not a merge, so an empty list
    /// detaches everything. Capped at
    /// `MAX_SKILL_REGISTRIES_PER_WORKSTATION`.
    pub skill_registries: Vec<SkillRegistryRefDto>,

    /// Properties this version of the SDK does not know, sent back as received.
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

impl crate::models::codec::Decode for UpdateWorkstationSkillRegistriesRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("skill_registries")?;
        let rest = fields.rest()?;
        Ok(Self {
            skill_registries: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdateWorkstationSkillRegistriesRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("skill_registries", &self.skill_registries)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdateWorkstationSkillRegistriesRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdateWorkstationSkillRegistriesRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
