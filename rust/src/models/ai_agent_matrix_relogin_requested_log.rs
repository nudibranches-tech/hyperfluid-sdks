// this file is @generated

/// Audit payload for a Matrix re-login request on an AI agent. The actor is the
/// enclosing request's `oauth_id`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AiAgentMatrixReloginRequestedLog {
    /// The agent's object name (`AiAgent` CR).
    pub agent: String,

    pub ai_agent_id: uuid::Uuid,

    /// The secrets the gateway is given again: the bot's password and its
    /// recovery key.
    pub secret_ids: Vec<uuid::Uuid>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AiAgentMatrixReloginRequestedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        agent: impl Into<String>,
        ai_agent_id: uuid::Uuid,
        secret_ids: Vec<uuid::Uuid>,
    ) -> Self {
        Self {
            agent: agent.into(),
            ai_agent_id,
            secret_ids,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AiAgentMatrixReloginRequestedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("agent")?;
        let field_1 = fields.required("ai_agent_id")?;
        let field_2 = fields.required("secret_ids")?;
        let rest = fields.rest()?;
        Ok(Self {
            agent: field_0,
            ai_agent_id: field_1,
            secret_ids: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AiAgentMatrixReloginRequestedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("agent", &self.agent)?;
        out.put("ai_agent_id", &self.ai_agent_id)?;
        out.put("secret_ids", &self.secret_ids)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AiAgentMatrixReloginRequestedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AiAgentMatrixReloginRequestedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
