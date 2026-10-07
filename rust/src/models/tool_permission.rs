// this file is @generated
use serde::{Deserialize, Serialize};

use super::permission_action::PermissionAction;

/// One tool's standing permission. `tool` is an opencode tool key (e.g. `bash`,
/// `edit`, `read`).
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct ToolPermission {
    pub action: PermissionAction,

    pub tool: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ToolPermission {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(action: PermissionAction, tool: impl Into<String>) -> Self {
        Self {
            action,
            tool: tool.into(),
            extra: serde_json::Map::new(),
        }
    }
}
