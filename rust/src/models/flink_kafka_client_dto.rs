// this file is @generated

/// An `application` Kafka client of a `grants`-mode cluster of the same harbor.
#[derive(Clone, Debug, PartialEq)]
pub struct FlinkKafkaClientDto {
    pub client_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FlinkKafkaClientDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(client_id: uuid::Uuid) -> Self {
        Self {
            client_id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for FlinkKafkaClientDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("client_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            client_id: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for FlinkKafkaClientDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("client_id", &self.client_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for FlinkKafkaClientDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for FlinkKafkaClientDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
