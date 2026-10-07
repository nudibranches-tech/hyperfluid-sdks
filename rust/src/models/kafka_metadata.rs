// this file is @generated
use serde::{Deserialize, Serialize};

use super::{kafka_consumer_group::KafkaConsumerGroup, kafka_topic_info::KafkaTopicInfo};

/// Dynamic metadata about the Kafka cluster (stored as JSONB)
#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct KafkaMetadata {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub cluster_id: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub consumer_groups: Option<Vec<KafkaConsumerGroup>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub topics: Option<Vec<KafkaTopicInfo>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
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
