// this file is @generated
use serde::{Deserialize, Serialize};

use super::message_attachment::MessageAttachment;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct PostMessageRequest {
    /// opencode agent/mode to run this turn under (e.g. "build" or "plan").
    /// Omitted → opencode uses the session default.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub agent: Option<String>,

    /// Images attached to the turn (pasted / dropped / picked in the composer).
    /// Each becomes a `data:` URL `file` part next to the text part. `content`
    /// may be empty when at least one attachment is present.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub attachments: Option<Vec<MessageAttachment>>,

    /// Raw user content; the BFF wraps it in the opencode message envelope.
    pub content: String,

    /// Model to run this turn on, as "providerID/modelID" (e.g.
    /// "openrouter/anthropic/claude-3.5-sonnet"). Split on the FIRST slash.
    /// Omitted → opencode uses the workstation default model.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub model: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PostMessageRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(content: impl Into<String>) -> Self {
        Self {
            agent: None,
            attachments: None,
            content: content.into(),
            model: None,
            extra: serde_json::Map::new(),
        }
    }
}
