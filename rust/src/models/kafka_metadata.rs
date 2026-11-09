// this file is @generated
use super::{kafka_consumer_group::KafkaConsumerGroup, kafka_topic_info::KafkaTopicInfo};

/// Dynamic metadata about the Kafka cluster (stored as JSONB)
#[derive(Clone, Debug, Default, PartialEq)]
#[non_exhaustive]
pub struct KafkaMetadata {
    pub cluster_id: Option<String>,

    pub consumer_groups: Option<Vec<KafkaConsumerGroup>>,

    pub topics: Option<Vec<KafkaTopicInfo>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl KafkaMetadata {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            cluster_id: None,
            consumer_groups: None,
            topics: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for KafkaMetadata {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("cluster_id")?;
        let field_1 = fields.optional("consumer_groups")?;
        let field_2 = fields.optional("topics")?;
        let rest = fields.rest()?;
        Ok(Self {
            cluster_id: field_0,
            consumer_groups: field_1,
            topics: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for KafkaMetadata {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "cluster_id", &self.cluster_id)?;
        crate::models::codec::put_some(out, "consumer_groups", &self.consumer_groups)?;
        crate::models::codec::put_some(out, "topics", &self.topics)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for KafkaMetadata {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for KafkaMetadata {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
