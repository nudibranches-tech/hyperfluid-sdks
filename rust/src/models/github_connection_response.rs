// this file is @generated
use serde::{Deserialize, Serialize};

/// Metadata for a stored `GithubConnection` (never includes the credential).
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct GithubConnectionResponse {
    /// GitHub base URL (`https://github.com` unless GHES).
    pub base_url: String,

    pub created_at: chrono::DateTime<chrono::Utc>,

    /// `"pat"` or `"github_app"`.
    pub kind: String,

    /// Connection name (leaf, as used in `CreateGithubRunnerRequest.connection`).
    pub name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl GithubConnectionResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        base_url: impl Into<String>,
        created_at: chrono::DateTime<chrono::Utc>,
        kind: impl Into<String>,
        name: impl Into<String>,
    ) -> Self {
        Self {
            base_url: base_url.into(),
            created_at,
            kind: kind.into(),
            name: name.into(),
            extra: serde_json::Map::new(),
        }
    }
}
