// this file is @generated
use super::llm_key_limit::LlmKeyLimit;

/// A higher budget or rate for one of the requester's own API keys.
#[derive(Clone, Debug, PartialEq)]
pub struct LlmKeyLimitRequest {
    pub api_key_id: uuid::Uuid,

    pub limit: LlmKeyLimit,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl LlmKeyLimitRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(api_key_id: uuid::Uuid, limit: impl Into<LlmKeyLimit>) -> Self {
        Self {
            api_key_id,
            limit: limit.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for LlmKeyLimitRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("api_key_id")?;
        let field_1 = fields.required("limit")?;
        let rest = fields.rest()?;
        Ok(Self {
            api_key_id: field_0,
            limit: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for LlmKeyLimitRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("api_key_id", &self.api_key_id)?;
        out.put("limit", &self.limit)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for LlmKeyLimitRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for LlmKeyLimitRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
