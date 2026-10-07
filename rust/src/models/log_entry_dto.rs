// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct LogEntryDto {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub container: Option<String>,

    pub message: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub namespace: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub pod: Option<String>,

    /// `stdout` | `stderr`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub stream: Option<String>,

    /// RFC3339 timestamp.
    pub ts: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl LogEntryDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(message: impl Into<String>, ts: impl Into<String>) -> Self {
        Self {
            container: None,
            message: message.into(),
            namespace: None,
            pod: None,
            stream: None,
            ts: ts.into(),
            extra: serde_json::Map::new(),
        }
    }
}
