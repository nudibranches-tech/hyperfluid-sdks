// this file is @generated
use serde::{Deserialize, Serialize};

use super::workspace_mode::WorkspaceMode;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct SessionWorkspaceRequest {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub branch: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub create_worktree: Option<bool>,

    pub mode: WorkspaceMode,

    pub repo: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub worktree: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SessionWorkspaceRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(mode: WorkspaceMode, repo: impl Into<String>) -> Self {
        Self {
            branch: None,
            create_worktree: None,
            mode,
            repo: repo.into(),
            worktree: None,
            extra: serde_json::Map::new(),
        }
    }
}
