// this file is @generated
use super::ai_agent_mail_status_dto::AiAgentMailStatusDto;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AiAgentStatusResponse {
    pub mail: Option<AiAgentMailStatusDto>,

    /// Human-readable detail for the current phase.
    pub message: Option<String>,

    /// Operator-reported phase: Pending, Provisioning, AwaitingServiceAccount,
    /// AwaitingRuntime, Running, Failed, Terminating.
    pub phase: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AiAgentStatusResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(phase: impl Into<String>) -> Self {
        Self {
            mail: None,
            message: None,
            phase: phase.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AiAgentStatusResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("mail")?;
        let field_1 = fields.optional("message")?;
        let field_2 = fields.required("phase")?;
        let rest = fields.rest()?;
        Ok(Self {
            mail: field_0,
            message: field_1,
            phase: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AiAgentStatusResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "mail", &self.mail)?;
        crate::models::codec::put_some(out, "message", &self.message)?;
        out.put("phase", &self.phase)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AiAgentStatusResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AiAgentStatusResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
