// this file is @generated
use serde::{Deserialize, Serialize};

use super::security_decision_log::SecurityDecisionLog;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AuditLogEventSecurityDecisionVariant {
    pub data: SecurityDecisionLog,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AuditLogEventSecurityDecisionVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data: SecurityDecisionLog) -> Self {
        Self {
            data,
            r#type: "security_decision".into(),
            extra: serde_json::Map::new(),
        }
    }
}
