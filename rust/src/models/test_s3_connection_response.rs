// this file is @generated

/// `success` is false when the probe ran and failed; `message` names the step
/// that failed (`endpoint`, `secret`, `bucket`, `list`) and never the key.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct TestS3ConnectionResponse {
    pub message: String,

    pub success: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TestS3ConnectionResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(message: impl Into<String>, success: bool) -> Self {
        Self {
            message: message.into(),
            success,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for TestS3ConnectionResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("message")?;
        let field_1 = fields.required("success")?;
        let rest = fields.rest()?;
        Ok(Self {
            message: field_0,
            success: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TestS3ConnectionResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("message", &self.message)?;
        out.put("success", &self.success)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TestS3ConnectionResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TestS3ConnectionResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
