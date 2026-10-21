// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct AskAiAgentRequest {
    /// Natural-language question for the agent.
    pub question: String,

    /// Conversation this question belongs to, so the agent can answer with the
    /// history of the exchange rather than treating every message as the first.
    ///
    /// Omit it to start a new conversation — the response carries the id that was
    /// minted, and sending it back on the next question continues the thread. Mail
    /// needs no equivalent: it derives its conversation from the message headers.
    ///
    /// This id IS the conversation's key: the same value comes back from
    /// `GET …/sessions` and addresses the transcript and delete routes. Typed as a
    /// `Uuid` so a value the read routes could not accept is rejected here rather
    /// than reaching the agent.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub session_id: Option<uuid::Uuid>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AskAiAgentRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(question: impl Into<String>) -> Self {
        Self {
            question: question.into(),
            session_id: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `session_id`.
    #[must_use]
    pub fn session_id(mut self, session_id: impl Into<uuid::Uuid>) -> Self {
        self.session_id = Some(session_id.into());
        self
    }
}
