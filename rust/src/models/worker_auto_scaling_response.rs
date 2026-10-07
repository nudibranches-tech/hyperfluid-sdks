// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct WorkerAutoScalingResponse {
    pub enabled: bool,

    pub max_replicas: i32,

    pub min_replicas: i32,

    pub target_cpu_utilization: i32,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub target_memory_utilization: Option<i32>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl WorkerAutoScalingResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        enabled: bool,
        max_replicas: i32,
        min_replicas: i32,
        target_cpu_utilization: i32,
    ) -> Self {
        Self {
            enabled,
            max_replicas,
            min_replicas,
            target_cpu_utilization,
            target_memory_utilization: None,
            extra: serde_json::Map::new(),
        }
    }
}
