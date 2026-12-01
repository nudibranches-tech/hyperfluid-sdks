// this file is @generated
use super::code_setup_state_dto::CodeSetupStateDto;

/// The profile's setup script, run once per sandbox before the first prompt.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CodeSetupDto {
    pub message: Option<String>,

    pub state: CodeSetupStateDto,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CodeSetupDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(state: impl Into<CodeSetupStateDto>) -> Self {
        Self {
            message: None,
            state: state.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CodeSetupDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("message")?;
        let field_1 = fields.required("state")?;
        let rest = fields.rest()?;
        Ok(Self {
            message: field_0,
            state: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CodeSetupDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "message", &self.message)?;
        out.put("state", &self.state)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CodeSetupDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CodeSetupDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
