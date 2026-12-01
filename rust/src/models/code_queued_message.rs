// this file is @generated
use super::{
    code_message_author::CodeMessageAuthor, code_queue_wait::CodeQueueWait,
    code_queued_attachment::CodeQueuedAttachment,
};

/// A message pending in the session's queue: waiting to be sent, or held by
/// the agent, which reads it at its next step.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CodeQueuedMessage {
    pub agent: Option<String>,

    pub attachments: Vec<CodeQueuedAttachment>,

    pub author: CodeMessageAuthor,

    /// "Send now" can join it to the running turn.
    pub can_steer: bool,

    /// A slash command that runs with `content` as arguments.
    pub command: Option<String>,

    /// The text as it will be sent, line comments included.
    pub content: String,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub effort: Option<String>,

    /// Refused or out of delivery attempts: it will not be sent, and can
    /// only be deleted.
    pub failed: bool,

    pub id: uuid::Uuid,

    pub last_error: Option<String>,

    pub model: Option<String>,

    /// The agent holds it and reads it at its next step: it then moves to the
    /// transcript. It can no longer be edited, deleted or reordered.
    pub steered: bool,

    pub wait: Option<CodeQueueWait>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CodeQueuedMessage {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        attachments: Vec<CodeQueuedAttachment>,
        author: CodeMessageAuthor,
        can_steer: bool,
        content: impl Into<String>,
        created_at: chrono::DateTime<chrono::Utc>,
        failed: bool,
        id: uuid::Uuid,
        steered: bool,
    ) -> Self {
        Self {
            agent: None,
            attachments,
            author,
            can_steer,
            command: None,
            content: content.into(),
            created_at,
            effort: None,
            failed,
            id,
            last_error: None,
            model: None,
            steered,
            wait: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CodeQueuedMessage {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("agent")?;
        let field_1 = fields.required("attachments")?;
        let field_2 = fields.required("author")?;
        let field_3 = fields.required("can_steer")?;
        let field_4 = fields.optional("command")?;
        let field_5 = fields.required("content")?;
        let field_6 = fields.required("created_at")?;
        let field_7 = fields.optional("effort")?;
        let field_8 = fields.required("failed")?;
        let field_9 = fields.required("id")?;
        let field_10 = fields.optional("last_error")?;
        let field_11 = fields.optional("model")?;
        let field_12 = fields.required("steered")?;
        let field_13 = fields.optional("wait")?;
        let rest = fields.rest()?;
        Ok(Self {
            agent: field_0,
            attachments: field_1,
            author: field_2,
            can_steer: field_3,
            command: field_4,
            content: field_5,
            created_at: field_6,
            effort: field_7,
            failed: field_8,
            id: field_9,
            last_error: field_10,
            model: field_11,
            steered: field_12,
            wait: field_13,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CodeQueuedMessage {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "agent", &self.agent)?;
        out.put("attachments", &self.attachments)?;
        out.put("author", &self.author)?;
        out.put("can_steer", &self.can_steer)?;
        crate::models::codec::put_some(out, "command", &self.command)?;
        out.put("content", &self.content)?;
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "effort", &self.effort)?;
        out.put("failed", &self.failed)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "last_error", &self.last_error)?;
        crate::models::codec::put_some(out, "model", &self.model)?;
        out.put("steered", &self.steered)?;
        crate::models::codec::put_some(out, "wait", &self.wait)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CodeQueuedMessage {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CodeQueuedMessage {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
