// this file is @generated
use super::skill_registry_scope_dto::SkillRegistryScopeDto;

/// A registry a workstation attaches, by name + scope. The wire field on
/// `DevWorkstation.spec` is snake_case `skill_registries`; this is one element
/// of it.
#[derive(Clone, Debug, PartialEq)]
pub struct SkillRegistryRefDto {
    /// Registry name (the CR name, and the directory it is mounted at inside the
    /// pod: `/run/skills/<name>`).
    pub name: String,

    pub scope: Option<SkillRegistryScopeDto>,

    /// Properties this version of the SDK does not know, sent back as received.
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

impl crate::models::codec::Decode for SkillRegistryRefDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("name")?;
        let field_1 = fields.optional("scope")?;
        let rest = fields.rest()?;
        Ok(Self {
            name: field_0,
            scope: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SkillRegistryRefDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "scope", &self.scope)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SkillRegistryRefDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SkillRegistryRefDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
