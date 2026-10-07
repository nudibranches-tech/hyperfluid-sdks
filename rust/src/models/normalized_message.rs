// this file is @generated
use serde::{Deserialize, Serialize};

use super::{message_part::MessagePart, message_role::MessageRole};

/// A chat message in the stable shape the React panel renders. The BFF
/// normalizes opencode's `{ info, parts }` envelope into this so the frontend
/// never has to know opencode's wire schema (and so an opencode upgrade can't
/// silently reshape the chat). `content` stays for a quick text-only render;
/// `parts` carries the full ordered agentic stream.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct NormalizedMessage {
    /// Whether opencode marked the message finished (`info.time.completed`).
    /// `false` on the assistant message of a turn still streaming — the UI
    /// uses this to decide which message hosts the live thinking indicator,
    /// so a follow-up send can't briefly animate the PREVIOUS turn's message.
    pub completed: bool,

    /// Concatenated text of every `text` part, in order.
    pub content: String,

    /// Cost in USD for the turn, if reported.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub cost: Option<f64>,

    /// ISO-8601 timestamp derived from opencode's `info.time.created` (epoch ms).
    pub created_at: String,

    /// Human-readable failure of the turn, when opencode aborted it
    /// (`info.error`, e.g. a provider rejecting the API key). The UI renders it
    /// as an error callout in the assistant bubble — without this, a failed
    /// turn shows as an EMPTY assistant message and looks like a mystery
    /// instead of an actionable error.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub error: Option<String>,

    /// Opencode message id (`msg_...`).
    pub id: String,

    /// Ordered agentic parts: prose, reasoning, tool calls, patches.
    pub parts: Vec<MessagePart>,

    pub role: MessageRole,

    pub session_id: String,

    /// Total tokens for the turn, if opencode reported a step-finish.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub tokens: Option<i32>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl NormalizedMessage {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        completed: bool,
        content: impl Into<String>,
        created_at: impl Into<String>,
        id: impl Into<String>,
        parts: Vec<MessagePart>,
        role: MessageRole,
        session_id: impl Into<String>,
    ) -> Self {
        Self {
            completed,
            content: content.into(),
            cost: None,
            created_at: created_at.into(),
            error: None,
            id: id.into(),
            parts,
            role,
            session_id: session_id.into(),
            tokens: None,
            extra: serde_json::Map::new(),
        }
    }
}
