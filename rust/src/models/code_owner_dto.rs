// this file is @generated
use super::code_principal_kind_dto::CodePrincipalKindDto;

/// A principal: a member named by email, or a service account by its name.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CodeOwnerDto {
    /// What the UI shows; absent when the console could not resolve it.
    pub display_name: Option<String>,

    pub kind: CodePrincipalKindDto,

    /// The member's email, or the service account's name.
    pub name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CodeOwnerDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(kind: impl Into<CodePrincipalKindDto>, name: impl Into<String>) -> Self {
        Self {
            display_name: None,
            kind: kind.into(),
            name: name.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CodeOwnerDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("display_name")?;
        let field_1 = fields.required("kind")?;
        let field_2 = fields.required("name")?;
        let rest = fields.rest()?;
        Ok(Self {
            display_name: field_0,
            kind: field_1,
            name: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CodeOwnerDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "display_name", &self.display_name)?;
        out.put("kind", &self.kind)?;
        out.put("name", &self.name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CodeOwnerDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CodeOwnerDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
