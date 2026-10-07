// this file is @generated
use serde::{Deserialize, Serialize};

/// Register at the GitHub organization level — the preferred scope (the
/// GitHub App needs only `Self-hosted runners: read & write`).
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct GithubRunnerScopeOrgVariant {
    pub kind: String,

    /// GitHub organization login (e.g. `nudibranches-tech`).
    pub login: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl GithubRunnerScopeOrgVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(login: impl Into<String>) -> Self {
        Self {
            kind: "org".into(),
            login: login.into(),
            extra: serde_json::Map::new(),
        }
    }
}
