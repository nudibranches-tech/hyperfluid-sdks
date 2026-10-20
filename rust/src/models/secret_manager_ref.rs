// this file is @generated
use serde::{Deserialize, Serialize};

use super::secret_manager_type::SecretManagerType;

/// Reference to a secret stored in an external secret manager.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct SecretManagerRef {
    /// Name identifying the secret in the control plane
    pub name: String,

    pub r#type: SecretManagerType,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SecretManagerRef {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>, r#type: SecretManagerType) -> Self {
        Self {
            name: name.into(),
            r#type,
            extra: serde_json::Map::new(),
        }
    }
}
