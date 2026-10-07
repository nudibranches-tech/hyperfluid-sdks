// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct GpgPublicKey {
    pub ascii_armor: String,

    pub key_id: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl GpgPublicKey {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(ascii_armor: impl Into<String>, key_id: impl Into<String>) -> Self {
        Self {
            ascii_armor: ascii_armor.into(),
            key_id: key_id.into(),
            extra: serde_json::Map::new(),
        }
    }
}
