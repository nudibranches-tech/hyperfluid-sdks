// this file is @generated
use serde::{Deserialize, Serialize};

/// Register on a single repository. Requires the far broader
/// `Administration: read & write` App permission.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct GithubRunnerScopeRepoVariant {
    pub kind: String,

    /// Repository name.
    pub name: String,

    /// Repository owner (user or organization login).
    pub owner: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl GithubRunnerScopeRepoVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>, owner: impl Into<String>) -> Self {
        Self {
            kind: "repo".into(),
            name: name.into(),
            owner: owner.into(),
            extra: serde_json::Map::new(),
        }
    }
}
