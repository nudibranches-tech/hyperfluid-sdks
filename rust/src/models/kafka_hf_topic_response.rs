// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct KafkaHfTopicResponse {
    pub config: std::collections::HashMap<String, String>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub id: uuid::Uuid,

    pub kafka_service_id: uuid::Uuid,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub message: Option<String>,

    pub name: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub observed_partitions: Option<i32>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub observed_replicas: Option<i32>,

    pub partitions: i32,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub replicas: Option<i32>,

    pub status: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub topic_id: Option<String>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl KafkaHfTopicResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        config: std::collections::HashMap<String, String>,
        created_at: chrono::DateTime<chrono::Utc>,
        id: uuid::Uuid,
        kafka_service_id: uuid::Uuid,
        name: impl Into<String>,
        partitions: i32,
        status: impl Into<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            config,
            created_at,
            id,
            kafka_service_id,
            message: None,
            name: name.into(),
            observed_partitions: None,
            observed_replicas: None,
            partitions,
            replicas: None,
            status: status.into(),
            topic_id: None,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}
