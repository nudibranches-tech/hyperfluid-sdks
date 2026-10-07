// this file is @generated
use serde::{Deserialize, Serialize};

use super::warning_severity::WarningSeverity;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct DeleteWarning {
    pub message: String,

    pub severity: WarningSeverity,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DeleteWarning {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(message: impl Into<String>, severity: WarningSeverity) -> Self {
        Self {
            message: message.into(),
            severity,
            extra: serde_json::Map::new(),
        }
    }
}
