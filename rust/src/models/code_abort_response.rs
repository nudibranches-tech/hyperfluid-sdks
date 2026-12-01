// this file is @generated
use super::code_queued_message::CodeQueuedMessage;

/// What a Stop answers.
#[derive(Clone, Debug, Default, PartialEq)]
#[non_exhaustive]
pub struct CodeAbortResponse {
    pub returned_message: Option<CodeQueuedMessage>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CodeAbortResponse {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            returned_message: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CodeAbortResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("returned_message")?;
        let rest = fields.rest()?;
        Ok(Self {
            returned_message: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CodeAbortResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "returned_message", &self.returned_message)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CodeAbortResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CodeAbortResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
