// this file is @generated
use super::message_attachment::MessageAttachment;

#[derive(Clone, Debug, PartialEq)]
pub struct PostMessageRequest {
    /// opencode agent/mode to run this turn under (e.g. "build" or "plan").
    /// Omitted → opencode uses the session default.
    pub agent: Option<Option<String>>,

    /// Images attached to the turn (pasted / dropped / picked in the composer).
    /// Each becomes a `data:` URL `file` part next to the text part. `content`
    /// may be empty when at least one attachment is present.
    pub attachments: Option<Vec<MessageAttachment>>,

    /// Raw user content; the BFF wraps it in the opencode message envelope.
    pub content: String,

    /// Model to run this turn on, as "providerID/modelID" (e.g.
    /// "openrouter/<provider>/<model>"). Split on the FIRST slash.
    /// Omitted → opencode uses the workstation default model.
    pub model: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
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
    pub fn attachments(mut self, attachments: impl Into<Vec<MessageAttachment>>) -> Self {
        self.attachments = Some(attachments.into());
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

impl crate::models::codec::Decode for PostMessageRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("agent")?;
        let field_1 = fields.optional("attachments")?;
        let field_2 = fields.required("content")?;
        let field_3 = fields.nullable("model")?;
        let rest = fields.rest()?;
        Ok(Self {
            agent: field_0,
            attachments: field_1,
            content: field_2,
            model: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PostMessageRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "agent", &self.agent)?;
        crate::models::codec::put_some(out, "attachments", &self.attachments)?;
        out.put("content", &self.content)?;
        crate::models::codec::put_some(out, "model", &self.model)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PostMessageRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PostMessageRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
