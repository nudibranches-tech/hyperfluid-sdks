// this file is @generated

#[derive(Clone, Debug, PartialEq)]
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
    pub session_id: Option<Option<uuid::Uuid>>,

    /// Properties this version of the SDK does not know, sent back as received.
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
        self.session_id = Some(Some(session_id.into()));
        self
    }

    /// Sends `session_id` as `null`, clearing it.
    #[must_use]
    pub fn clear_session_id(mut self) -> Self {
        self.session_id = Some(None);
        self
    }
}

impl crate::models::codec::Decode for AskAiAgentRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("question")?;
        let field_1 = fields.nullable("session_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            question: field_0,
            session_id: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AskAiAgentRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("question", &self.question)?;
        crate::models::codec::put_some(out, "session_id", &self.session_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AskAiAgentRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AskAiAgentRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
