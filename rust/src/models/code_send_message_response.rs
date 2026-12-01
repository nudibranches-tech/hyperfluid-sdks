// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CodeSendMessageResponse {
    /// The message is pending in the session's queue, not in the transcript
    /// yet: the agent is running a turn and reads it at its next step, or it
    /// waits for the end of the turn (a slash command, a change of model or
    /// agent) or for the sandbox (asleep or starting; the request also woke
    /// it).
    pub queued: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CodeSendMessageResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(queued: bool) -> Self {
        Self {
            queued,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CodeSendMessageResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("queued")?;
        let rest = fields.rest()?;
        Ok(Self {
            queued: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CodeSendMessageResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("queued", &self.queued)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CodeSendMessageResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CodeSendMessageResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
