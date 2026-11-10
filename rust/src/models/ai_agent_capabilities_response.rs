// this file is @generated
use super::ai_agent_capability_response::AiAgentCapabilityResponse;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AiAgentCapabilitiesResponse {
    pub capabilities: Vec<AiAgentCapabilityResponse>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AiAgentCapabilitiesResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(capabilities: Vec<AiAgentCapabilityResponse>) -> Self {
        Self {
            capabilities,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AiAgentCapabilitiesResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("capabilities")?;
        let rest = fields.rest()?;
        Ok(Self {
            capabilities: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AiAgentCapabilitiesResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("capabilities", &self.capabilities)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AiAgentCapabilitiesResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AiAgentCapabilitiesResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
