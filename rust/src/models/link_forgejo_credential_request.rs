// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct LinkForgejoCredentialRequest {
    /// Name of the Git Credential secret to keep the token in. Absent:
    /// `<environment>/git/forgejo-<your Forgejo login>`. An existing Git
    /// Credential of that name gets the new token.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl LinkForgejoCredentialRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            name: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `name`.
    #[must_use]
    pub fn name(mut self, name: impl Into<String>) -> Self {
        self.name = Some(name.into());
        self
    }
}
