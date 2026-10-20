// this file is @generated
use serde::{Deserialize, Serialize};

use super::github_connection_credential_dto::GithubConnectionCredentialDto;

/// Request body for creating a `GithubConnection`.
///
/// Not `Serialize` for the same reason as [`GithubConnectionCredentialDto`]:
/// it carries one.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateGithubConnectionRequest {
    /// GitHub base URL. Defaults to `https://github.com`; set for GHES.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub base_url: Option<String>,

    pub credential: GithubConnectionCredentialDto,

    /// Connection name — a DNS-1123-style label (lowercase alphanumerics and
    /// hyphens), unique per organization.
    pub name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateGithubConnectionRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(credential: GithubConnectionCredentialDto, name: impl Into<String>) -> Self {
        Self {
            base_url: None,
            credential,
            name: name.into(),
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
