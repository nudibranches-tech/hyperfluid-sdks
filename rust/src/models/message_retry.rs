// this file is @generated

/// A provider call failed and the engine tries again. It sits on a message
/// that is still streaming.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct MessageRetry {
    /// ISO-8601 time of the attempt, empty when unknown.
    pub at: String,

    /// The attempt about to run, starting at 2.
    pub attempt: i32,

    /// What the failed attempt reported.
    pub error: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl MessageRetry {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(at: impl Into<String>, attempt: i32, error: impl Into<String>) -> Self {
        Self {
            at: at.into(),
            attempt,
            error: error.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for MessageRetry {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("at")?;
        let field_1 = fields.required("attempt")?;
        let field_2 = fields.required("error")?;
        let rest = fields.rest()?;
        Ok(Self {
            at: field_0,
            attempt: field_1,
            error: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for MessageRetry {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("at", &self.at)?;
        out.put("attempt", &self.attempt)?;
        out.put("error", &self.error)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for MessageRetry {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for MessageRetry {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
