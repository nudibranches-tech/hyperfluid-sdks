// this file is @generated
use serde::{Deserialize, Serialize};

use super::worker_auto_scaling::WorkerAutoScaling;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct TrinoInternalConfig {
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
    pub worker_auto_scaling: Option<WorkerAutoScaling>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub worker_cpu: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub worker_memory: Option<String>,

    pub worker_replicas: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TrinoInternalConfig {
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

    /// Sets `coordinator_cpu`.
    #[must_use]
    pub fn coordinator_cpu(mut self, coordinator_cpu: impl Into<String>) -> Self {
        self.coordinator_cpu = Some(coordinator_cpu.into());
        self
    }

    /// Sets `coordinator_memory`.
    #[must_use]
    pub fn coordinator_memory(mut self, coordinator_memory: impl Into<String>) -> Self {
        self.coordinator_memory = Some(coordinator_memory.into());
        self
    }

    /// Sets `hash_partition_count`.
    #[must_use]
    pub fn hash_partition_count(mut self, hash_partition_count: impl Into<i32>) -> Self {
        self.hash_partition_count = Some(hash_partition_count.into());
        self
    }

    /// Sets `max_memory_per_node`.
    #[must_use]
    pub fn max_memory_per_node(mut self, max_memory_per_node: impl Into<String>) -> Self {
        self.max_memory_per_node = Some(max_memory_per_node.into());
        self
    }

    /// Sets `query_max_execution_time`.
    #[must_use]
    pub fn query_max_execution_time(mut self, query_max_execution_time: impl Into<String>) -> Self {
        self.query_max_execution_time = Some(query_max_execution_time.into());
        self
    }

    /// Sets `query_max_memory`.
    #[must_use]
    pub fn query_max_memory(mut self, query_max_memory: impl Into<String>) -> Self {
        self.query_max_memory = Some(query_max_memory.into());
        self
    }

    /// Sets `task_concurrency`.
    #[must_use]
    pub fn task_concurrency(mut self, task_concurrency: impl Into<i32>) -> Self {
        self.task_concurrency = Some(task_concurrency.into());
        self
    }

    /// Sets `worker_auto_scaling`.
    #[must_use]
    pub fn worker_auto_scaling(
        mut self,
        worker_auto_scaling: impl Into<WorkerAutoScaling>,
    ) -> Self {
        self.worker_auto_scaling = Some(worker_auto_scaling.into());
        self
    }

    /// Sets `worker_cpu`.
    #[must_use]
    pub fn worker_cpu(mut self, worker_cpu: impl Into<String>) -> Self {
        self.worker_cpu = Some(worker_cpu.into());
        self
    }

    /// Sets `worker_memory`.
    #[must_use]
    pub fn worker_memory(mut self, worker_memory: impl Into<String>) -> Self {
        self.worker_memory = Some(worker_memory.into());
        self
    }
}
