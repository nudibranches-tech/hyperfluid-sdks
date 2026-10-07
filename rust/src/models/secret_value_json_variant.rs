// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct SecretValueJsonVariant {
    pub r#type: String,

    pub value: serde_json::Value,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SecretValueJsonVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(value: serde_json::Value) -> Self {
        Self {
            r#type: "json".into(),
            value,
            extra: serde_json::Map::new(),
        }
    }
}
