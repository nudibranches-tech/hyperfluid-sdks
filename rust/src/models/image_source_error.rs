// this file is @generated
use super::resolve_failure_reason::ResolveFailureReason;

/// Why a check produced no image.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ImageSourceError {
    pub message: String,

    pub reason: ResolveFailureReason,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ImageSourceError {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(message: impl Into<String>, reason: impl Into<ResolveFailureReason>) -> Self {
        Self {
            message: message.into(),
            reason: reason.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ImageSourceError {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("message")?;
        let field_1 = fields.required("reason")?;
        let rest = fields.rest()?;
        Ok(Self {
            message: field_0,
            reason: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ImageSourceError {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("message", &self.message)?;
        out.put("reason", &self.reason)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ImageSourceError {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ImageSourceError {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
