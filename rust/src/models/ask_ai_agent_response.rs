// this file is @generated

#[derive(Clone, Debug, PartialEq)]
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

impl crate::models::codec::Decode for AskAiAgentResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("answer")?;
        let field_1 = fields.required("session_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            answer: field_0,
            session_id: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AskAiAgentResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("answer", &self.answer)?;
        out.put("session_id", &self.session_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AskAiAgentResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AskAiAgentResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
