// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct SecretRefSpecResponse {
    pub env_var_name: String,

    pub secret_name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SecretRefSpecResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(env_var_name: impl Into<String>, secret_name: impl Into<String>) -> Self {
        Self {
            env_var_name: env_var_name.into(),
            secret_name: secret_name.into(),
            extra: serde_json::Map::new(),
        }
    }
}
