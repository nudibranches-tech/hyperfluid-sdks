// this file is @generated
use serde::{Deserialize, Serialize};

/// Fine-grained or classic PAT. Escape hatch — GitHub App installs are
/// preferred (narrower permissions).
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct GithubConnectionCredentialDtoPatVariant {
    pub kind: String,

    /// The token. Org-scoped pools need `manage_runners:org` (classic:
    /// `admin:org`); repo-scoped pools need repo admin.
    pub token: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl GithubConnectionCredentialDtoPatVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(token: impl Into<String>) -> Self {
        Self {
            kind: "pat".into(),
            token: token.into(),
            extra: serde_json::Map::new(),
        }
    }
}
