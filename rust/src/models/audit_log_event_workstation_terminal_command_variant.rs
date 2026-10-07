// this file is @generated
use serde::{Deserialize, Serialize};

use super::workstation_terminal_command_log::WorkstationTerminalCommandLog;

/// A command line submitted in a dev workstation terminal. Same audience
/// and same exclusion as [`Self::WorkstationAgentRequest`].
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AuditLogEventWorkstationTerminalCommandVariant {
    pub data: WorkstationTerminalCommandLog,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AuditLogEventWorkstationTerminalCommandVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data: WorkstationTerminalCommandLog) -> Self {
        Self {
            data,
            r#type: "workstation_terminal_command".into(),
            extra: serde_json::Map::new(),
        }
    }
}
