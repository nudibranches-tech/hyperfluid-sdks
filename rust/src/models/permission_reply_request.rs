// this file is @generated
use super::permission_reply::PermissionReply;

#[derive(Clone, Debug, PartialEq)]
pub struct PermissionReplyRequest {
    /// Optional human note forwarded to opencode (e.g. a reject reason).
    pub message: Option<Option<String>>,

    pub reply: PermissionReply,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PermissionReplyRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(reply: impl Into<PermissionReply>) -> Self {
        Self {
            message: None,
            reply: reply.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `message`.
    #[must_use]
    pub fn message(mut self, message: impl Into<String>) -> Self {
        self.message = Some(Some(message.into()));
        self
    }

    /// Sends `message` as `null`, clearing it.
    #[must_use]
    pub fn clear_message(mut self) -> Self {
        self.message = Some(None);
        self
    }
}

impl crate::models::codec::Decode for PermissionReplyRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("message")?;
        let field_1 = fields.required("reply")?;
        let rest = fields.rest()?;
        Ok(Self {
            message: field_0,
            reply: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PermissionReplyRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "message", &self.message)?;
        out.put("reply", &self.reply)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PermissionReplyRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PermissionReplyRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
