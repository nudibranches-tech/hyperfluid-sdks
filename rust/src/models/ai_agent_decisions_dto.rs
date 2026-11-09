// this file is @generated
use super::agent_decision_use_dto::AgentDecisionUseDto;

/// Decision models the agent consults (decision-models.md section 6.2).
///
/// `routing` is accepted on a routing agent only, `grounding` on an agent that can
/// retrieve content (`search` or `query`). A threshold left out is the runtime's
/// constant (routing 0.80, grounding 0.50) and is never filled in here.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct AiAgentDecisionsDto {
    pub grounding: Option<AgentDecisionUseDto>,

    pub routing: Option<AgentDecisionUseDto>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AiAgentDecisionsDto {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            grounding: None,
            routing: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `grounding`.
    #[must_use]
    pub fn grounding(mut self, grounding: impl Into<AgentDecisionUseDto>) -> Self {
        self.grounding = Some(grounding.into());
        self
    }

    /// Sets `routing`.
    #[must_use]
    pub fn routing(mut self, routing: impl Into<AgentDecisionUseDto>) -> Self {
        self.routing = Some(routing.into());
        self
    }
}

impl crate::models::codec::Decode for AiAgentDecisionsDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("grounding")?;
        let field_1 = fields.optional("routing")?;
        let rest = fields.rest()?;
        Ok(Self {
            grounding: field_0,
            routing: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AiAgentDecisionsDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "grounding", &self.grounding)?;
        crate::models::codec::put_some(out, "routing", &self.routing)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AiAgentDecisionsDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AiAgentDecisionsDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
