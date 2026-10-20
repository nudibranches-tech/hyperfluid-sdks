// this file is @generated
use serde::{Deserialize, Serialize};

use super::git_provider::GitProvider;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct TestGitCredentialRequest {
    /// The instance, as the source would name it. Absent means the provider's
    /// public instance, or the environment's own Forgejo.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub base_url: Option<String>,

    /// Name of the Git Credential secret.
    pub credential: String,

    pub provider: GitProvider,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TestGitCredentialRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(credential: impl Into<String>, provider: GitProvider) -> Self {
        Self {
            base_url: None,
            credential: credential.into(),
            provider,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `base_url`.
    #[must_use]
    pub fn base_url(mut self, base_url: impl Into<String>) -> Self {
        self.base_url = Some(base_url.into());
        self
    }
}
