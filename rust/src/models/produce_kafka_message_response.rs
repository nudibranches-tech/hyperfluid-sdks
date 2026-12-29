// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ProduceKafkaMessageResponse {
    pub offset: i64,

    pub partition: i32,

    pub timestamp_ms: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ProduceKafkaMessageResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(offset: i64, partition: i32, timestamp_ms: i64) -> Self {
        Self {
            offset,
            partition,
            timestamp_ms,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ProduceKafkaMessageResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("offset")?;
        let field_1 = fields.required("partition")?;
        let field_2 = fields.required("timestamp_ms")?;
        let rest = fields.rest()?;
        Ok(Self {
            offset: field_0,
            partition: field_1,
            timestamp_ms: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ProduceKafkaMessageResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("offset", &self.offset)?;
        out.put("partition", &self.partition)?;
        out.put("timestamp_ms", &self.timestamp_ms)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ProduceKafkaMessageResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ProduceKafkaMessageResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
