// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct SessionWorkspace {
    pub branch: String,

    pub directory: String,

    pub repo: String,

    pub worktree: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SessionWorkspace {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        branch: impl Into<String>,
        directory: impl Into<String>,
        repo: impl Into<String>,
        worktree: bool,
    ) -> Self {
        Self {
            branch: branch.into(),
            directory: directory.into(),
            repo: repo.into(),
            worktree,
            extra: serde_json::Map::new(),
        }
    }
}
