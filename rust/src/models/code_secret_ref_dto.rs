// this file is @generated
use super::code_secret_scope_dto::CodeSecretScopeDto;

/// A secret of the organization's secret manager, by name.
#[derive(Clone, Debug, PartialEq)]
pub struct CodeSecretRefDto {
    pub name: String,

    pub scope: Option<CodeSecretScopeDto>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CodeSecretRefDto {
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
    pub fn scope(mut self, scope: impl Into<CodeSecretScopeDto>) -> Self {
        self.scope = Some(scope.into());
        self
    }
}

impl crate::models::codec::Decode for CodeSecretRefDto {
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

impl crate::models::codec::Encode for CodeSecretRefDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "scope", &self.scope)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CodeSecretRefDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CodeSecretRefDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
