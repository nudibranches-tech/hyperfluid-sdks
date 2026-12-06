// this file is @generated
use super::{request_channel::RequestChannel, request_payload::RequestPayload};

#[derive(Clone, Debug, PartialEq)]
pub struct CreateAccessRequestBody {
    pub channel: Option<Option<RequestChannel>>,

    /// Why the access is needed, 1 to 2000 characters. Shown to the approvers
    /// in the console; never copied into an email or the audit log.
    pub justification: String,

    /// The console page the request was asked from, so the requester can be
    /// sent back: a harbor-relative path of `[a-z0-9/_\-.$]`, at most 512
    /// characters, with no scheme, no host and no `..`. One leading `/` is
    /// dropped. Anything else is refused with 400.
    pub origin_path: Option<Option<String>>,

    pub payload: RequestPayload,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateAccessRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(justification: impl Into<String>, payload: impl Into<RequestPayload>) -> Self {
        Self {
            channel: None,
            justification: justification.into(),
            origin_path: None,
            payload: payload.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `channel`.
    #[must_use]
    pub fn channel(mut self, channel: impl Into<RequestChannel>) -> Self {
        self.channel = Some(Some(channel.into()));
        self
    }

    /// Sends `channel` as `null`, clearing it.
    #[must_use]
    pub fn clear_channel(mut self) -> Self {
        self.channel = Some(None);
        self
    }

    /// Sets `origin_path`.
    #[must_use]
    pub fn origin_path(mut self, origin_path: impl Into<String>) -> Self {
        self.origin_path = Some(Some(origin_path.into()));
        self
    }

    /// Sends `origin_path` as `null`, clearing it.
    #[must_use]
    pub fn clear_origin_path(mut self) -> Self {
        self.origin_path = Some(None);
        self
    }
}

impl crate::models::codec::Decode for CreateAccessRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("channel")?;
        let field_1 = fields.required("justification")?;
        let field_2 = fields.nullable("origin_path")?;
        let field_3 = fields.required("payload")?;
        let rest = fields.rest()?;
        Ok(Self {
            channel: field_0,
            justification: field_1,
            origin_path: field_2,
            payload: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateAccessRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "channel", &self.channel)?;
        out.put("justification", &self.justification)?;
        crate::models::codec::put_some(out, "origin_path", &self.origin_path)?;
        out.put("payload", &self.payload)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateAccessRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateAccessRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
