// this file is @generated
use super::llm_key_limit_request::LlmKeyLimitRequest;

#[derive(Clone, Debug, PartialEq)]
pub struct RequestPayloadLlmKeyLimitVariant {
    pub kind: String,

    pub payload: LlmKeyLimitRequest,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RequestPayloadLlmKeyLimitVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(payload: LlmKeyLimitRequest) -> Self {
        Self {
            kind: "llm_key_limit".into(),
            payload,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RequestPayloadLlmKeyLimitVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("kind")?;
        let field_1 = fields.required("payload")?;
        let rest = fields.rest()?;
        Ok(Self {
            kind: field_0,
            payload: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RequestPayloadLlmKeyLimitVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("kind", &self.kind)?;
        out.put("payload", &self.payload)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RequestPayloadLlmKeyLimitVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RequestPayloadLlmKeyLimitVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
