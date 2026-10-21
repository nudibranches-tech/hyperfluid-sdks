// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct LinkForgejoCredentialResponse {
    /// Name of the Git Credential secret that holds the token.
    pub credential: String,

    /// An existing secret of that name was given the new token.
    pub replaced: bool,

    /// Forgejo login the token acts as: the caller's own.
    pub username: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl LinkForgejoCredentialResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(credential: impl Into<String>, replaced: bool, username: impl Into<String>) -> Self {
        Self {
            credential: credential.into(),
            replaced,
            username: username.into(),
            extra: serde_json::Map::new(),
        }
    }
}
