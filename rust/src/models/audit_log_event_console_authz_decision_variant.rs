// this file is @generated
use serde::{Deserialize, Serialize};

use super::console_authz_decision_log::ConsoleAuthzDecisionLog;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AuditLogEventConsoleAuthzDecisionVariant {
    pub data: ConsoleAuthzDecisionLog,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AuditLogEventConsoleAuthzDecisionVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data: ConsoleAuthzDecisionLog) -> Self {
        Self {
            data,
            r#type: "console_authz_decision".into(),
            extra: serde_json::Map::new(),
        }
    }
}
