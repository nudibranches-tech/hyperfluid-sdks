// this file is @generated
use super::workstation_agent_request_log::WorkstationAgentRequestLog;

/// A request a user made of the agent inside a dev workstation, recorded
/// because the organization is in workstation audit mode.
///
/// Content, not a decision. Not part of the tenant audit trail: it is
/// served only by the workstation transcript endpoint, behind
/// `Permission::DevWorkstationAuditRead`, and is filtered out of
/// `GET /api/v1/audit-logs` the way platform-admin actions are.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AuditLogEventWorkstationAgentRequestVariant {
    pub data: WorkstationAgentRequestLog,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AuditLogEventWorkstationAgentRequestVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data: WorkstationAgentRequestLog) -> Self {
        Self {
            data,
            r#type: "workstation_agent_request".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AuditLogEventWorkstationAgentRequestVariant {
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

impl crate::models::codec::Encode for AuditLogEventWorkstationAgentRequestVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("data", &self.data)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AuditLogEventWorkstationAgentRequestVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AuditLogEventWorkstationAgentRequestVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
