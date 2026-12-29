// this file is @generated
use super::attachment_ref::AttachmentRef;

#[derive(Clone, Debug, Default, PartialEq)]
pub struct CodeSendMessageRequest {
    pub agent: Option<Option<String>>,

    /// Files of any type already uploaded to the session's sandbox (see
    /// `code_upload_attachment`), at most 8, 25 MiB each and 50 MiB together.
    /// A file the turn's model reads natively (an image to an image model) is
    /// read back and sent to it; any other stays where it is, and the prompt
    /// names its path.
    pub attachments: Option<Vec<AttachmentRef>>,

    /// A `command`-kind slash command to run with `content` as arguments.
    pub command: Option<Option<String>>,

    /// The prompt, or the arguments of `command`. May be empty when
    /// attachments are present.
    pub content: Option<String>,

    pub effort: Option<Option<String>>,

    /// The composer sends again a message Stop handed back to it. Sent to an
    /// idle agent, it goes before the messages still waiting in the queue.
    pub handed_back: Option<bool>,

    pub model: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CodeSendMessageRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            agent: None,
            attachments: None,
            command: None,
            content: None,
            effort: None,
            handed_back: None,
            model: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `agent`.
    #[must_use]
    pub fn agent(mut self, agent: impl Into<String>) -> Self {
        self.agent = Some(Some(agent.into()));
        self
    }

    /// Sends `agent` as `null`, clearing it.
    #[must_use]
    pub fn clear_agent(mut self) -> Self {
        self.agent = Some(None);
        self
    }

    /// Sets `attachments`.
    #[must_use]
    pub fn attachments(mut self, attachments: impl Into<Vec<AttachmentRef>>) -> Self {
        self.attachments = Some(attachments.into());
        self
    }

    /// Sets `command`.
    #[must_use]
    pub fn command(mut self, command: impl Into<String>) -> Self {
        self.command = Some(Some(command.into()));
        self
    }

    /// Sends `command` as `null`, clearing it.
    #[must_use]
    pub fn clear_command(mut self) -> Self {
        self.command = Some(None);
        self
    }

    /// Sets `content`.
    #[must_use]
    pub fn content(mut self, content: impl Into<String>) -> Self {
        self.content = Some(content.into());
        self
    }

    /// Sets `effort`.
    #[must_use]
    pub fn effort(mut self, effort: impl Into<String>) -> Self {
        self.effort = Some(Some(effort.into()));
        self
    }

    /// Sends `effort` as `null`, clearing it.
    #[must_use]
    pub fn clear_effort(mut self) -> Self {
        self.effort = Some(None);
        self
    }

    /// Sets `handed_back`.
    #[must_use]
    pub fn handed_back(mut self, handed_back: impl Into<bool>) -> Self {
        self.handed_back = Some(handed_back.into());
        self
    }

    /// Sets `model`.
    #[must_use]
    pub fn model(mut self, model: impl Into<String>) -> Self {
        self.model = Some(Some(model.into()));
        self
    }

    /// Sends `model` as `null`, clearing it.
    #[must_use]
    pub fn clear_model(mut self) -> Self {
        self.model = Some(None);
        self
    }
}

impl crate::models::codec::Decode for CodeSendMessageRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("agent")?;
        let field_1 = fields.optional("attachments")?;
        let field_2 = fields.nullable("command")?;
        let field_3 = fields.optional("content")?;
        let field_4 = fields.nullable("effort")?;
        let field_5 = fields.optional("handed_back")?;
        let field_6 = fields.nullable("model")?;
        let rest = fields.rest()?;
        Ok(Self {
            agent: field_0,
            attachments: field_1,
            command: field_2,
            content: field_3,
            effort: field_4,
            handed_back: field_5,
            model: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CodeSendMessageRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "agent", &self.agent)?;
        crate::models::codec::put_some(out, "attachments", &self.attachments)?;
        crate::models::codec::put_some(out, "command", &self.command)?;
        crate::models::codec::put_some(out, "content", &self.content)?;
        crate::models::codec::put_some(out, "effort", &self.effort)?;
        crate::models::codec::put_some(out, "handed_back", &self.handed_back)?;
        crate::models::codec::put_some(out, "model", &self.model)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CodeSendMessageRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CodeSendMessageRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
