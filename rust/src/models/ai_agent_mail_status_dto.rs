// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    ai_agent_mail_mode_dto::AiAgentMailModeDto, ai_agent_mailbox_phase_dto::AiAgentMailboxPhaseDto,
};

/// Mail runtime state (PRD-006 FR7): mode, resolved address, and — managed
/// mode only — a phase/message mirroring the owned `MailAccount`. Read-only,
/// sourced verbatim from `AiAgent.status.mail` (the console never talks to
/// Stalwart, ADR-0027 §2).
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AiAgentMailStatusDto {
    /// The address the agent is reachable at. `None` in managed mode until
    /// the mailbox is provisioned.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub address: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub message: Option<String>,

    pub mode: AiAgentMailModeDto,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub phase: Option<AiAgentMailboxPhaseDto>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AiAgentMailStatusDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(mode: AiAgentMailModeDto) -> Self {
        Self {
            address: None,
            message: None,
            mode,
            phase: None,
            extra: serde_json::Map::new(),
        }
    }
}
