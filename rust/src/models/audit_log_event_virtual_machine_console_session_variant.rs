// this file is @generated
use serde::{Deserialize, Serialize};

use super::virtual_machine_console_session_log::VirtualMachineConsoleSessionLog;

/// A browser console session (VNC or serial) on a virtual machine was
/// opened or closed. Recorded at both ends so a session's duration and the
/// reason it ended are on the ledger.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AuditLogEventVirtualMachineConsoleSessionVariant {
    pub data: VirtualMachineConsoleSessionLog,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AuditLogEventVirtualMachineConsoleSessionVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data: VirtualMachineConsoleSessionLog) -> Self {
        Self {
            data,
            r#type: "virtual_machine_console_session".into(),
            extra: serde_json::Map::new(),
        }
    }
}
