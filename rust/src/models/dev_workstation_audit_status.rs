// this file is @generated
use serde::{Deserialize, Serialize};

use super::preview_posture::PreviewPosture;

/// What this workstation's user is told. Carries no transcript content: a
/// notice is not a read of the record.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct DevWorkstationAuditStatus {
    /// Requests sent to the agent are recorded.
    pub agent_requests_recorded: bool,

    pub preview_posture: PreviewPosture,

    /// Is anything at all being recorded on this workstation?
    pub recording: bool,

    /// Days a record is kept. `None` when nothing is being recorded.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub retention_days: Option<i32>,

    /// Command lines submitted in a terminal are recorded.
    pub terminal_commands_recorded: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DevWorkstationAuditStatus {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        agent_requests_recorded: bool,
        preview_posture: PreviewPosture,
        recording: bool,
        terminal_commands_recorded: bool,
    ) -> Self {
        Self {
            agent_requests_recorded,
            preview_posture,
            recording,
            retention_days: None,
            terminal_commands_recorded,
            extra: serde_json::Map::new(),
        }
    }
}
