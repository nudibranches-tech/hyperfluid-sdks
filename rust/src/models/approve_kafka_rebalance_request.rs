// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct ApproveKafkaRebalanceRequest {
    /// The id the request answered with.
    pub request_id: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ApproveKafkaRebalanceRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(request_id: impl Into<String>) -> Self {
        Self {
            request_id: request_id.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ApproveKafkaRebalanceRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("request_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            request_id: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ApproveKafkaRebalanceRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("request_id", &self.request_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ApproveKafkaRebalanceRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ApproveKafkaRebalanceRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
