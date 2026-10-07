// this file is @generated
use serde::{Deserialize, Serialize};

/// One chat conversation in the list.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AiAgentSessionSummary {
    pub created_at: chrono::DateTime<chrono::Utc>,

    pub id: uuid::Uuid,

    /// Always `web` on this endpoint — carried through from the agent rather than
    /// stripped, so a client can assert it.
    pub interface: String,

    pub last_activity_at: chrono::DateTime<chrono::Utc>,

    /// The opening question, or the mail subject for a thread. Absent for a
    /// conversation that has not been titled yet.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub title: Option<String>,

    /// Messages stored, counting both sides.
    pub turns: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AiAgentSessionSummary {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        id: uuid::Uuid,
        interface: impl Into<String>,
        last_activity_at: chrono::DateTime<chrono::Utc>,
        turns: i64,
    ) -> Self {
        Self {
            created_at,
            id,
            interface: interface.into(),
            last_activity_at,
            title: None,
            turns,
            extra: serde_json::Map::new(),
        }
    }
}
