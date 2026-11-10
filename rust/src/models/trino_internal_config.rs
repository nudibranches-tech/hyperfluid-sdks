// this file is @generated
use super::worker_auto_scaling::WorkerAutoScaling;

#[derive(Clone, Debug, PartialEq)]
pub struct TrinoInternalConfig {
    pub coordinator_cpu: Option<String>,

    pub coordinator_memory: Option<String>,

    pub hash_partition_count: Option<i32>,

    pub max_memory_per_node: Option<String>,

    pub query_max_execution_time: Option<String>,

    pub query_max_memory: Option<String>,

    pub task_concurrency: Option<i32>,

    pub worker_auto_scaling: Option<WorkerAutoScaling>,

    pub worker_cpu: Option<String>,

    pub worker_memory: Option<String>,

    pub worker_replicas: i32,

    /// Properties this version of the SDK does not know, sent back as received.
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

impl crate::models::codec::Decode for TrinoInternalConfig {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("coordinator_cpu")?;
        let field_1 = fields.optional("coordinator_memory")?;
        let field_2 = fields.optional("hash_partition_count")?;
        let field_3 = fields.optional("max_memory_per_node")?;
        let field_4 = fields.optional("query_max_execution_time")?;
        let field_5 = fields.optional("query_max_memory")?;
        let field_6 = fields.optional("task_concurrency")?;
        let field_7 = fields.optional("worker_auto_scaling")?;
        let field_8 = fields.optional("worker_cpu")?;
        let field_9 = fields.optional("worker_memory")?;
        let field_10 = fields.required("worker_replicas")?;
        let rest = fields.rest()?;
        Ok(Self {
            coordinator_cpu: field_0,
            coordinator_memory: field_1,
            hash_partition_count: field_2,
            max_memory_per_node: field_3,
            query_max_execution_time: field_4,
            query_max_memory: field_5,
            task_concurrency: field_6,
            worker_auto_scaling: field_7,
            worker_cpu: field_8,
            worker_memory: field_9,
            worker_replicas: field_10,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TrinoInternalConfig {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "coordinator_cpu", &self.coordinator_cpu)?;
        crate::models::codec::put_some(out, "coordinator_memory", &self.coordinator_memory)?;
        crate::models::codec::put_some(out, "hash_partition_count", &self.hash_partition_count)?;
        crate::models::codec::put_some(out, "max_memory_per_node", &self.max_memory_per_node)?;
        crate::models::codec::put_some(
            out,
            "query_max_execution_time",
            &self.query_max_execution_time,
        )?;
        crate::models::codec::put_some(out, "query_max_memory", &self.query_max_memory)?;
        crate::models::codec::put_some(out, "task_concurrency", &self.task_concurrency)?;
        crate::models::codec::put_some(out, "worker_auto_scaling", &self.worker_auto_scaling)?;
        crate::models::codec::put_some(out, "worker_cpu", &self.worker_cpu)?;
        crate::models::codec::put_some(out, "worker_memory", &self.worker_memory)?;
        out.put("worker_replicas", &self.worker_replicas)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TrinoInternalConfig {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TrinoInternalConfig {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
