// this file is @generated
use serde::{Deserialize, Serialize};

use super::agent_worktree::AgentWorktree;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AgentWorkspaces {
    pub branches: Vec<String>,

    pub current_branch: String,

    pub worktrees: Vec<AgentWorktree>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AgentWorkspaces {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        branches: Vec<String>,
        current_branch: impl Into<String>,
        worktrees: Vec<AgentWorktree>,
    ) -> Self {
        Self {
            branches,
            current_branch: current_branch.into(),
            worktrees,
            extra: serde_json::Map::new(),
        }
    }
}
