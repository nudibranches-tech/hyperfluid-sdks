// this file is @generated
use serde::{Deserialize, Serialize};

use super::ai_agent_mail_status_dto::AiAgentMailStatusDto;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AiAgentStatusResponse {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub mail: Option<AiAgentMailStatusDto>,

    /// Human-readable detail for the current phase.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub message: Option<String>,

    /// Operator-reported phase: Pending, Provisioning, AwaitingServiceAccount,
    /// AwaitingRuntime, Running, Failed, Terminating.
    pub phase: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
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
