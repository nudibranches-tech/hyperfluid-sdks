// this file is @generated
use serde::{Deserialize, Serialize};

/// Reference to a platform secret by name. Resolved at reconcile time and
/// dropped at `mount_path` inside the container.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct FileMountSourceInputSecretManagerVariant {
    pub secret_name: String,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FileMountSourceInputSecretManagerVariant {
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
