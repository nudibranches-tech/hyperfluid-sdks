// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct KafkaTopicInfo {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub cleanup_policy: Option<String>,

    pub name: String,

    pub partitions: i32,

    pub replication_factor: i32,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub retention_ms: Option<i64>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl KafkaTopicInfo {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>, partitions: i32, replication_factor: i32) -> Self {
        Self {
            cleanup_policy: None,
            name: name.into(),
            partitions,
            replication_factor,
            retention_ms: None,
            extra: serde_json::Map::new(),
        }
    }
}
