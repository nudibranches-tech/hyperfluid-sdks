// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateKafkaHfTopicRequest {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub config: Option<std::collections::HashMap<String, String>>,

    pub name: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub partitions: Option<i32>,

    /// `None` = inherit the owning KafkaHFService's `replication_factor`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub replicas: Option<i32>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateKafkaHfTopicRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>) -> Self {
        Self {
            config: None,
            name: name.into(),
            partitions: None,
            replicas: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `config`.
    #[must_use]
    pub fn config(mut self, config: impl Into<std::collections::HashMap<String, String>>) -> Self {
        self.config = Some(config.into());
        self
    }

    /// Sets `partitions`.
    #[must_use]
    pub fn partitions(mut self, partitions: impl Into<i32>) -> Self {
        self.partitions = Some(partitions.into());
        self
    }

    /// Sets `replicas`.
    #[must_use]
    pub fn replicas(mut self, replicas: impl Into<i32>) -> Self {
        self.replicas = Some(replicas.into());
        self
    }
}
