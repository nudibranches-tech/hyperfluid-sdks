// this file is @generated
use serde::{Deserialize, Serialize};

/// A sender pattern used to filter inbound email by the `From` address.
/// The pattern is matched case-insensitively as an exact address or domain suffix.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct SenderPattern {
    pub pattern: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SenderPattern {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(pattern: impl Into<String>) -> Self {
        Self {
            pattern: pattern.into(),
            extra: serde_json::Map::new(),
        }
    }
}
