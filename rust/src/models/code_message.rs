// this file is @generated
use super::{
    code_message_author::CodeMessageAuthor, message_part::MessagePart, message_retry::MessageRetry,
    message_role::MessageRole,
};

/// A message of the session's conversation: opencode's, normalized, plus who
/// sent it. `author` is absent on assistant messages and on user messages the
/// console did not send (a slash command, a terminal client).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CodeMessage {
    /// Whether opencode marked the message finished (`info.time.completed`).
    /// `false` on the assistant message of a turn still streaming — the UI
    /// uses this to decide which message hosts the live thinking indicator,
    /// so a follow-up send can't briefly animate the PREVIOUS turn's message.
    pub completed: bool,

    /// Concatenated text of every `text` part, in order.
    pub content: String,

    /// Cost in USD for the turn, if reported.
    pub cost: Option<f64>,

    /// ISO-8601 timestamp derived from opencode's `info.time.created` (epoch ms).
    pub created_at: String,

    /// Human-readable failure of the turn, when opencode aborted it
    /// (`info.error`, e.g. a provider rejecting the API key). The UI renders it
    /// as an error callout in the assistant bubble — without this, a failed
    /// turn shows as an EMPTY assistant message and looks like a mystery
    /// instead of an actionable error.
    pub error: Option<String>,

    /// Opencode message id (`msg_...`).
    pub id: String,

    /// Ordered agentic parts: prose, reasoning, tool calls, patches.
    pub parts: Vec<MessagePart>,

    pub retry: Option<MessageRetry>,

    pub role: MessageRole,

    pub session_id: String,

    /// Total tokens for the turn, if opencode reported a step-finish.
    pub tokens: Option<i32>,

    pub author: Option<CodeMessageAuthor>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CodeMessage {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        completed: bool,
        content: impl Into<String>,
        created_at: impl Into<String>,
        id: impl Into<String>,
        parts: Vec<MessagePart>,
        role: impl Into<MessageRole>,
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
            retry: None,
            role: role.into(),
            session_id: session_id.into(),
            tokens: None,
            author: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CodeMessage {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("completed")?;
        let field_1 = fields.required("content")?;
        let field_2 = fields.optional("cost")?;
        let field_3 = fields.required("created_at")?;
        let field_4 = fields.optional("error")?;
        let field_5 = fields.required("id")?;
        let field_6 = fields.required("parts")?;
        let field_7 = fields.optional("retry")?;
        let field_8 = fields.required("role")?;
        let field_9 = fields.required("session_id")?;
        let field_10 = fields.optional("tokens")?;
        let field_11 = fields.optional("author")?;
        let rest = fields.rest()?;
        Ok(Self {
            completed: field_0,
            content: field_1,
            cost: field_2,
            created_at: field_3,
            error: field_4,
            id: field_5,
            parts: field_6,
            retry: field_7,
            role: field_8,
            session_id: field_9,
            tokens: field_10,
            author: field_11,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CodeMessage {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("completed", &self.completed)?;
        out.put("content", &self.content)?;
        crate::models::codec::put_some(out, "cost", &self.cost)?;
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "error", &self.error)?;
        out.put("id", &self.id)?;
        out.put("parts", &self.parts)?;
        crate::models::codec::put_some(out, "retry", &self.retry)?;
        out.put("role", &self.role)?;
        out.put("session_id", &self.session_id)?;
        crate::models::codec::put_some(out, "tokens", &self.tokens)?;
        crate::models::codec::put_some(out, "author", &self.author)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CodeMessage {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CodeMessage {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
