// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateKafkaHfServiceRequest {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub broker_replicas: Option<i32>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub cpu_limit: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub cpu_request: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub memory_limit: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub memory_request: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub min_insync_replicas: Option<i32>,

    pub name: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub replication_factor: Option<i32>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub schema_registry_enabled: Option<bool>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub storage_size_gb: Option<i32>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateKafkaHfServiceRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>) -> Self {
        Self {
            broker_replicas: None,
            cpu_limit: None,
            cpu_request: None,
            description: None,
            memory_limit: None,
            memory_request: None,
            min_insync_replicas: None,
            name: name.into(),
            replication_factor: None,
            schema_registry_enabled: None,
            storage_size_gb: None,
            extra: serde_json::Map::new(),
        }
    }
}
