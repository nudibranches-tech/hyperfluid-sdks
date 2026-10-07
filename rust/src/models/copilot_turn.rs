// this file is @generated
use serde::{Deserialize, Serialize};

/// One prior exchange, replayed to the model so iteration has context
/// ("add the same for 2025") without the client resending full widgets
/// (issue #2955).
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CopilotTurn {
    pub content: String,

    /// "user" or "assistant".
    pub role: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CopilotTurn {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(content: impl Into<String>, role: impl Into<String>) -> Self {
        Self {
            content: content.into(),
            role: role.into(),
            extra: serde_json::Map::new(),
        }
    }
}
