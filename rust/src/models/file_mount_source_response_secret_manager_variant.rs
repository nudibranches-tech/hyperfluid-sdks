// this file is @generated
use serde::{Deserialize, Serialize};

/// Content comes from a platform secret manager entry.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct FileMountSourceResponseSecretManagerVariant {
    /// Name of the secret in the control-plane secret store.
    pub secret_name: String,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FileMountSourceResponseSecretManagerVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(secret_name: impl Into<String>) -> Self {
        Self {
            secret_name: secret_name.into(),
            r#type: "SecretManager".into(),
            extra: serde_json::Map::new(),
        }
    }
}
