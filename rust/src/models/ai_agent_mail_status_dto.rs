// this file is @generated
use super::{
    ai_agent_mail_mode_dto::AiAgentMailModeDto, ai_agent_mailbox_phase_dto::AiAgentMailboxPhaseDto,
};

/// Mail runtime state (PRD-006 FR7): mode, resolved address, and — managed
/// mode only — a phase/message mirroring the owned `MailAccount`. Read-only,
/// sourced verbatim from `AiAgent.status.mail` (the console never talks to
/// Stalwart, ADR-0027 §2).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AiAgentMailStatusDto {
    /// The address the agent is reachable at. `None` in managed mode until
    /// the mailbox is provisioned.
    pub address: Option<String>,

    pub message: Option<String>,

    pub mode: AiAgentMailModeDto,

    pub phase: Option<AiAgentMailboxPhaseDto>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AiAgentMailStatusDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(mode: impl Into<AiAgentMailModeDto>) -> Self {
        Self {
            address: None,
            message: None,
            mode: mode.into(),
            phase: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AiAgentMailStatusDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("address")?;
        let field_1 = fields.optional("message")?;
        let field_2 = fields.required("mode")?;
        let field_3 = fields.optional("phase")?;
        let rest = fields.rest()?;
        Ok(Self {
            address: field_0,
            message: field_1,
            mode: field_2,
            phase: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AiAgentMailStatusDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "address", &self.address)?;
        crate::models::codec::put_some(out, "message", &self.message)?;
        out.put("mode", &self.mode)?;
        crate::models::codec::put_some(out, "phase", &self.phase)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AiAgentMailStatusDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AiAgentMailStatusDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
