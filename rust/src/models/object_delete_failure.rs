// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ObjectDeleteFailure {
    /// The S3 error code, e.g. `AccessDenied`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub code: Option<String>,

    pub key: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub message: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ObjectDeleteFailure {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(key: impl Into<String>) -> Self {
        Self {
            code: None,
            key: key.into(),
            message: None,
            extra: serde_json::Map::new(),
        }
    }
}
