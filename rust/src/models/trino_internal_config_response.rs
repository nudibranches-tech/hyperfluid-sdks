// this file is @generated
use serde::{Deserialize, Serialize};

use super::worker_auto_scaling_response::WorkerAutoScalingResponse;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct TrinoInternalConfigResponse {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub coordinator_cpu: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub coordinator_memory: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub hash_partition_count: Option<i32>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub max_memory_per_node: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub query_max_execution_time: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub query_max_memory: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub task_concurrency: Option<i32>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub worker_auto_scaling: Option<WorkerAutoScalingResponse>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub worker_cpu: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub worker_memory: Option<String>,

    pub worker_replicas: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TrinoInternalConfigResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(worker_replicas: i32) -> Self {
        Self {
            coordinator_cpu: None,
            coordinator_memory: None,
            hash_partition_count: None,
            max_memory_per_node: None,
            query_max_execution_time: None,
            query_max_memory: None,
            task_concurrency: None,
            worker_auto_scaling: None,
            worker_cpu: None,
            worker_memory: None,
            worker_replicas,
            extra: serde_json::Map::new(),
        }
    }
}
