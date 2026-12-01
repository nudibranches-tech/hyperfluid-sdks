// this file is @generated
use super::code_secret_ref_dto::CodeSecretRefDto;

/// An environment variable read from a secret; the value is never echoed.
#[derive(Clone, Debug, PartialEq)]
pub struct CodeSecretVariableDto {
    pub name: String,

    pub secret: CodeSecretRefDto,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CodeSecretVariableDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>, secret: CodeSecretRefDto) -> Self {
        Self {
            name: name.into(),
            secret,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CodeSecretVariableDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("name")?;
        let field_1 = fields.required("secret")?;
        let rest = fields.rest()?;
        Ok(Self {
            name: field_0,
            secret: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CodeSecretVariableDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("name", &self.name)?;
        out.put("secret", &self.secret)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CodeSecretVariableDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CodeSecretVariableDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
