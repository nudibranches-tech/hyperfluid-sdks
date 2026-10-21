// this file is @generated
use serde::{Deserialize, Serialize};

use super::github_connection_credential_dto::GithubConnectionCredentialDto;

/// Request body for updating a `GithubConnection`.
///
/// Not `Serialize`, for the same reason as [`CreateGithubConnectionRequest`].
///
/// The credential is mandatory even when only the host is moving. A stored
/// credential is write-only — no endpoint hands one back — so there is nothing
/// to partially edit, and re-proving the replacement against the effective host
/// is what keeps "I updated the connection" from meaning "my pools start
/// failing at the next token refresh".
///
/// The name is not editable: it is what every pool's `connection_secret_name`
/// resolves through, so a rename is a delete plus a create, not an update.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct UpdateGithubConnectionRequest {
    /// GitHub base URL. Absent keeps the stored host; changing it is refused
    /// while any runner pool still registers against the old one.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub base_url: Option<String>,

    pub credential: GithubConnectionCredentialDto,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateGithubConnectionRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(credential: GithubConnectionCredentialDto) -> Self {
        Self {
            base_url: None,
            credential,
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
