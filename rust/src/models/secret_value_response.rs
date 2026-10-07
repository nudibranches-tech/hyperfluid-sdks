// this file is @generated
use serde::{Deserialize, Serialize};

use super::secret_value::SecretValue;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct SecretValueResponse {
    pub name: String,

    pub value: SecretValue,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SecretValueResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>, value: SecretValue) -> Self {
        Self {
            name: name.into(),
            value,
            extra: serde_json::Map::new(),
        }
    }
}
