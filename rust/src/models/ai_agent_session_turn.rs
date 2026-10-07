// this file is @generated
use serde::{Deserialize, Serialize};

/// One message of a transcript.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AiAgentSessionTurn {
    pub content: String,

    pub created_at: chrono::DateTime<chrono::Utc>,

    /// `user` or `assistant`.
    pub role: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AiAgentSessionTurn {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        content: impl Into<String>,
        created_at: chrono::DateTime<chrono::Utc>,
        role: impl Into<String>,
    ) -> Self {
        Self {
            content: content.into(),
            created_at,
            role: role.into(),
            extra: serde_json::Map::new(),
        }
    }
}
