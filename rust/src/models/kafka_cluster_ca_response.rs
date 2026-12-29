// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct KafkaClusterCaResponse {
    /// The cluster CA certificate, PEM. Clients pin it to verify the brokers.
    pub pem: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl KafkaClusterCaResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(pem: impl Into<String>) -> Self {
        Self {
            pem: pem.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for KafkaClusterCaResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("pem")?;
        let rest = fields.rest()?;
        Ok(Self {
            pem: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for KafkaClusterCaResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("pem", &self.pem)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for KafkaClusterCaResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for KafkaClusterCaResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
