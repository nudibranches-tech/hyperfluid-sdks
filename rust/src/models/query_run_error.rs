// this file is @generated

/// Why a run failed: the status and message `POST /api/v1/tiny-query/execute`
/// would have answered with.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct QueryRunError {
    pub message: String,

    pub status: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl QueryRunError {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(message: impl Into<String>, status: i32) -> Self {
        Self {
            message: message.into(),
            status,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for QueryRunError {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("message")?;
        let field_1 = fields.required("status")?;
        let rest = fields.rest()?;
        Ok(Self {
            message: field_0,
            status: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for QueryRunError {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("message", &self.message)?;
        out.put("status", &self.status)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for QueryRunError {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for QueryRunError {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
