// this file is @generated
use super::widen_window_request::WidenWindowRequest;

/// A question after the result, or the resume of a paused run (no message).
#[derive(Clone, Debug, Default, PartialEq)]
pub struct FollowUpLogInvestigationRequest {
    /// 1 to 2000 characters. Empty on a paused run resumes it.
    pub message: Option<String>,

    pub widen_window: Option<Option<WidenWindowRequest>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FollowUpLogInvestigationRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            message: None,
            widen_window: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `message`.
    #[must_use]
    pub fn message(mut self, message: impl Into<String>) -> Self {
        self.message = Some(message.into());
        self
    }

    /// Sets `widen_window`.
    #[must_use]
    pub fn widen_window(mut self, widen_window: impl Into<WidenWindowRequest>) -> Self {
        self.widen_window = Some(Some(widen_window.into()));
        self
    }

    /// Sends `widen_window` as `null`, clearing it.
    #[must_use]
    pub fn clear_widen_window(mut self) -> Self {
        self.widen_window = Some(None);
        self
    }
}

impl crate::models::codec::Decode for FollowUpLogInvestigationRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("message")?;
        let field_1 = fields.nullable("widen_window")?;
        let rest = fields.rest()?;
        Ok(Self {
            message: field_0,
            widen_window: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for FollowUpLogInvestigationRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "message", &self.message)?;
        crate::models::codec::put_some(out, "widen_window", &self.widen_window)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for FollowUpLogInvestigationRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for FollowUpLogInvestigationRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
