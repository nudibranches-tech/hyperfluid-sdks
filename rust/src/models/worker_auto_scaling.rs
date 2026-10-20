// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct WorkerAutoScaling {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub enabled: Option<bool>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub max_replicas: Option<i32>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub min_replicas: Option<i32>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub target_cpu_utilization: Option<i32>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub target_memory_utilization: Option<i32>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl WorkerAutoScaling {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            enabled: None,
            max_replicas: None,
            min_replicas: None,
            target_cpu_utilization: None,
            target_memory_utilization: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `enabled`.
    #[must_use]
    pub fn enabled(mut self, enabled: impl Into<bool>) -> Self {
        self.enabled = Some(enabled.into());
        self
    }

    /// Sets `max_replicas`.
    #[must_use]
    pub fn max_replicas(mut self, max_replicas: impl Into<i32>) -> Self {
        self.max_replicas = Some(max_replicas.into());
        self
    }

    /// Sets `min_replicas`.
    #[must_use]
    pub fn min_replicas(mut self, min_replicas: impl Into<i32>) -> Self {
        self.min_replicas = Some(min_replicas.into());
        self
    }

    /// Sets `target_cpu_utilization`.
    #[must_use]
    pub fn target_cpu_utilization(mut self, target_cpu_utilization: impl Into<i32>) -> Self {
        self.target_cpu_utilization = Some(target_cpu_utilization.into());
        self
    }

    /// Sets `target_memory_utilization`.
    #[must_use]
    pub fn target_memory_utilization(mut self, target_memory_utilization: impl Into<i32>) -> Self {
        self.target_memory_utilization = Some(target_memory_utilization.into());
        self
    }
}
