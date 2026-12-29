// this file is @generated
use super::{kafka_header_input::KafkaHeaderInput, kafka_value_encoding::KafkaValueEncoding};

#[derive(Clone, Debug, PartialEq)]
pub struct ProduceKafkaMessageRequest {
    pub headers: Option<Vec<KafkaHeaderInput>>,

    /// Produced as UTF-8.
    pub key: Option<Option<String>>,

    /// Absent: the broker's partitioner picks.
    pub partition: Option<Option<i32>>,

    /// At most 1 MiB once decoded.
    pub value: String,

    pub value_encoding: KafkaValueEncoding,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ProduceKafkaMessageRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(value: impl Into<String>, value_encoding: impl Into<KafkaValueEncoding>) -> Self {
        Self {
            headers: None,
            key: None,
            partition: None,
            value: value.into(),
            value_encoding: value_encoding.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `headers`.
    #[must_use]
    pub fn headers(mut self, headers: impl Into<Vec<KafkaHeaderInput>>) -> Self {
        self.headers = Some(headers.into());
        self
    }

    /// Sets `key`.
    #[must_use]
    pub fn key(mut self, key: impl Into<String>) -> Self {
        self.key = Some(Some(key.into()));
        self
    }

    /// Sends `key` as `null`, clearing it.
    #[must_use]
    pub fn clear_key(mut self) -> Self {
        self.key = Some(None);
        self
    }

    /// Sets `partition`.
    #[must_use]
    pub fn partition(mut self, partition: impl Into<i32>) -> Self {
        self.partition = Some(Some(partition.into()));
        self
    }

    /// Sends `partition` as `null`, clearing it.
    #[must_use]
    pub fn clear_partition(mut self) -> Self {
        self.partition = Some(None);
        self
    }
}

impl crate::models::codec::Decode for ProduceKafkaMessageRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("headers")?;
        let field_1 = fields.nullable("key")?;
        let field_2 = fields.nullable("partition")?;
        let field_3 = fields.required("value")?;
        let field_4 = fields.required("value_encoding")?;
        let rest = fields.rest()?;
        Ok(Self {
            headers: field_0,
            key: field_1,
            partition: field_2,
            value: field_3,
            value_encoding: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ProduceKafkaMessageRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "headers", &self.headers)?;
        crate::models::codec::put_some(out, "key", &self.key)?;
        crate::models::codec::put_some(out, "partition", &self.partition)?;
        out.put("value", &self.value)?;
        out.put("value_encoding", &self.value_encoding)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ProduceKafkaMessageRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ProduceKafkaMessageRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
