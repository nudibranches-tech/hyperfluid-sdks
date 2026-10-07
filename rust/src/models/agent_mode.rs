// this file is @generated
use serde::{Deserialize, Serialize};

/// An opencode agent/mode the user can switch between (Build, Plan, ...). The
/// chat toolbar renders one toggle per primary agent.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AgentMode {
    /// One-line description from opencode.
    pub description: String,

    /// "primary" (user-launchable) or "subagent" (callable by others).
    pub mode: String,

    /// opencode agent name (e.g. "build", "plan").
    pub name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AgentMode {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        description: impl Into<String>,
        mode: impl Into<String>,
        name: impl Into<String>,
    ) -> Self {
        Self {
            description: description.into(),
            mode: mode.into(),
            name: name.into(),
            extra: serde_json::Map::new(),
        }
    }
}
