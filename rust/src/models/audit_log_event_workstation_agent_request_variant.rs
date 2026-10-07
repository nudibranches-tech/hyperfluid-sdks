// this file is @generated
use serde::{Deserialize, Serialize};

use super::workstation_agent_request_log::WorkstationAgentRequestLog;

/// A request a user made of the agent inside a dev workstation, recorded
/// because the organization is in workstation audit mode.
///
/// Content, not a decision. Not part of the tenant audit trail: it is
/// served only by the workstation transcript endpoint, behind
/// `Permission::DevWorkstationAuditRead`, and is filtered out of
/// `GET /api/v1/audit-logs` the way platform-admin actions are.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AuditLogEventWorkstationAgentRequestVariant {
    pub data: WorkstationAgentRequestLog,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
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
