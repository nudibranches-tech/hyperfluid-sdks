// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AskAiAgentResponse {
    /// The agent's answer, plain text.
    pub answer: String,

    /// The conversation this answer belongs to — either the id the caller sent, or
    /// a freshly minted one. Echoed so a client that did not supply one still ends
    /// up with a conversation it can continue, and so the id format has a single
    /// authority rather than every caller inventing its own.
    pub session_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AskAiAgentResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(answer: impl Into<String>, session_id: uuid::Uuid) -> Self {
        Self {
            answer: answer.into(),
            session_id,
            extra: serde_json::Map::new(),
        }
    }
}
