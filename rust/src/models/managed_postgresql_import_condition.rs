// this file is @generated
use serde::{Deserialize, Serialize};

/// Condition of the import CR, as the operator last wrote it.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ManagedPostgresqlImportCondition {
    pub message: String,

    pub reason: String,

    pub status: String,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ManagedPostgresqlImportCondition {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        message: impl Into<String>,
        reason: impl Into<String>,
        status: impl Into<String>,
        r#type: impl Into<String>,
    ) -> Self {
        Self {
            message: message.into(),
            reason: reason.into(),
            status: status.into(),
            r#type: r#type.into(),
            extra: serde_json::Map::new(),
        }
    }
}
