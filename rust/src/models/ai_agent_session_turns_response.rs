// this file is @generated
use super::ai_agent_session_turn::AiAgentSessionTurn;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AiAgentSessionTurnsResponse {
    pub turns: Vec<AiAgentSessionTurn>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AiAgentSessionTurnsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(turns: Vec<AiAgentSessionTurn>) -> Self {
        Self {
            turns,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AiAgentSessionTurnsResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("turns")?;
        let rest = fields.rest()?;
        Ok(Self {
            turns: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AiAgentSessionTurnsResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("turns", &self.turns)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AiAgentSessionTurnsResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AiAgentSessionTurnsResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
