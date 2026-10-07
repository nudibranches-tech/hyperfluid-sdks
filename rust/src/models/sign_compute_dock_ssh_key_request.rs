// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct SignComputeDockSshKeyRequest {
    /// The caller's SSH **public** key in OpenSSH authorized-keys format
    /// (e.g. `ssh-ed25519 AAAA... user@host`). Never a private key.
    pub public_key: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SignComputeDockSshKeyRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(public_key: impl Into<String>) -> Self {
        Self {
            public_key: public_key.into(),
            extra: serde_json::Map::new(),
        }
    }
}
