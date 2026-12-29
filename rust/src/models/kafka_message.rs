// this file is @generated
use super::{
    kafka_header::KafkaHeader, kafka_payload::KafkaPayload,
    kafka_timestamp_type::KafkaTimestampType,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct KafkaMessage {
    pub headers: Vec<KafkaHeader>,

    pub key: KafkaPayload,

    pub offset: i64,

    pub partition: i32,

    /// Milliseconds since the Unix epoch; `null` when the broker holds none.
    pub timestamp_ms: Option<i64>,

    pub timestamp_type: KafkaTimestampType,

    pub value: KafkaPayload,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl KafkaMessage {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        headers: Vec<KafkaHeader>,
        key: KafkaPayload,
        offset: i64,
        partition: i32,
        timestamp_type: impl Into<KafkaTimestampType>,
        value: KafkaPayload,
    ) -> Self {
        Self {
            headers,
            key,
            offset,
            partition,
            timestamp_ms: None,
            timestamp_type: timestamp_type.into(),
            value,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for KafkaMessage {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("headers")?;
        let field_1 = fields.required("key")?;
        let field_2 = fields.required("offset")?;
        let field_3 = fields.required("partition")?;
        let field_4 = fields.optional("timestamp_ms")?;
        let field_5 = fields.required("timestamp_type")?;
        let field_6 = fields.required("value")?;
        let rest = fields.rest()?;
        Ok(Self {
            headers: field_0,
            key: field_1,
            offset: field_2,
            partition: field_3,
            timestamp_ms: field_4,
            timestamp_type: field_5,
            value: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for KafkaMessage {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("headers", &self.headers)?;
        out.put("key", &self.key)?;
        out.put("offset", &self.offset)?;
        out.put("partition", &self.partition)?;
        crate::models::codec::put_some(out, "timestamp_ms", &self.timestamp_ms)?;
        out.put("timestamp_type", &self.timestamp_type)?;
        out.put("value", &self.value)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for KafkaMessage {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for KafkaMessage {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
