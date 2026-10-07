// this file is @generated
use serde::{Deserialize, Serialize};

/// Result of executing an [`ActionType`] — the DML ran (and was audited via
/// query history); this reports the outcome, not the affected rows.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ActionResult {
    pub action_type_id: uuid::Uuid,

    pub executed: bool,

    pub message: String,

    pub operation: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ActionResult {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        action_type_id: uuid::Uuid,
        executed: bool,
        message: impl Into<String>,
        operation: impl Into<String>,
    ) -> Self {
        Self {
            action_type_id,
            executed,
            message: message.into(),
            operation: operation.into(),
            extra: serde_json::Map::new(),
        }
    }
}
