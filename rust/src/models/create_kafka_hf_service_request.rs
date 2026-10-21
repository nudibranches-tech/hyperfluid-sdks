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

    /// Sets `broker_replicas`.
    #[must_use]
    pub fn broker_replicas(mut self, broker_replicas: impl Into<i32>) -> Self {
        self.broker_replicas = Some(broker_replicas.into());
        self
    }

    /// Sets `cpu_limit`.
    #[must_use]
    pub fn cpu_limit(mut self, cpu_limit: impl Into<String>) -> Self {
        self.cpu_limit = Some(cpu_limit.into());
        self
    }

    /// Sets `cpu_request`.
    #[must_use]
    pub fn cpu_request(mut self, cpu_request: impl Into<String>) -> Self {
        self.cpu_request = Some(cpu_request.into());
        self
    }

    /// Sets `description`.
    #[must_use]
    pub fn description(mut self, description: impl Into<String>) -> Self {
        self.description = Some(description.into());
        self
    }

    /// Sets `memory_limit`.
    #[must_use]
    pub fn memory_limit(mut self, memory_limit: impl Into<String>) -> Self {
        self.memory_limit = Some(memory_limit.into());
        self
    }

    /// Sets `memory_request`.
    #[must_use]
    pub fn memory_request(mut self, memory_request: impl Into<String>) -> Self {
        self.memory_request = Some(memory_request.into());
        self
    }

    /// Sets `min_insync_replicas`.
    #[must_use]
    pub fn min_insync_replicas(mut self, min_insync_replicas: impl Into<i32>) -> Self {
        self.min_insync_replicas = Some(min_insync_replicas.into());
        self
    }

    /// Sets `replication_factor`.
    #[must_use]
    pub fn replication_factor(mut self, replication_factor: impl Into<i32>) -> Self {
        self.replication_factor = Some(replication_factor.into());
        self
    }

    /// Sets `schema_registry_enabled`.
    #[must_use]
    pub fn schema_registry_enabled(mut self, schema_registry_enabled: impl Into<bool>) -> Self {
        self.schema_registry_enabled = Some(schema_registry_enabled.into());
        self
    }

    /// Sets `storage_size_gb`.
    #[must_use]
    pub fn storage_size_gb(mut self, storage_size_gb: impl Into<i32>) -> Self {
        self.storage_size_gb = Some(storage_size_gb.into());
        self
    }
}
