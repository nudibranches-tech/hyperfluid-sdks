// this file is @generated
use super::ai_agent_matrix_relogin_requested_log::AiAgentMatrixReloginRequestedLog;

/// A user asked for an agent's Matrix bot to log in again (ADR-0058 §6): the
/// operator then mounts the bot's password and recovery key in its channel
/// gateway for a bounded time. Written after every accepted request, best-effort
/// like the audit rows that follow a write already made (a failed write is
/// logged, the request is not undone). Names the agent and the secrets, never a
/// value.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AuditLogEventAiAgentMatrixReloginRequestedVariant {
    pub data: AiAgentMatrixReloginRequestedLog,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AuditLogEventAiAgentMatrixReloginRequestedVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data: AiAgentMatrixReloginRequestedLog) -> Self {
        Self {
            data,
            r#type: "ai_agent_matrix_relogin_requested".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AuditLogEventAiAgentMatrixReloginRequestedVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("data")?;
        let field_1 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            data: field_0,
            r#type: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AuditLogEventAiAgentMatrixReloginRequestedVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("data", &self.data)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AuditLogEventAiAgentMatrixReloginRequestedVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AuditLogEventAiAgentMatrixReloginRequestedVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
