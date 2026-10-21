// this file is @generated
use serde::{Deserialize, Serialize};

/// A compute partition (one Slinky NodeSet + Slurm partition).
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct PartitionInput {
    /// CPU per compute node (e.g. `"2"`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub cpu: Option<String>,

    /// Whether this is the cluster's default partition.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub default: Option<bool>,

    /// GPUs per compute node. Omit for CPU-only partitions.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub gpu: Option<i32>,

    /// Memory per compute node (e.g. `"4Gi"`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub memory: Option<String>,

    /// Partition name (DNS-1123 label, unique within the dock).
    pub name: String,

    /// Maximum compute nodes (also the partition `MaxNodes` cap).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub node_max: Option<i32>,

    /// Minimum running compute nodes (`0` = scale-to-zero).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub node_min: Option<i32>,

    /// Maximum wall-clock time for a job (Slurm `MaxTime`, e.g. `"04:00:00"`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub walltime_max: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PartitionInput {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>) -> Self {
        Self {
            cpu: None,
            default: None,
            gpu: None,
            memory: None,
            name: name.into(),
            node_max: None,
            node_min: None,
            walltime_max: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `cpu`.
    #[must_use]
    pub fn cpu(mut self, cpu: impl Into<String>) -> Self {
        self.cpu = Some(cpu.into());
        self
    }

    /// Sets `default`.
    #[must_use]
    pub fn default(mut self, default: impl Into<bool>) -> Self {
        self.default = Some(default.into());
        self
    }

    /// Sets `gpu`.
    #[must_use]
    pub fn gpu(mut self, gpu: impl Into<i32>) -> Self {
        self.gpu = Some(gpu.into());
        self
    }

    /// Sets `memory`.
    #[must_use]
    pub fn memory(mut self, memory: impl Into<String>) -> Self {
        self.memory = Some(memory.into());
        self
    }

    /// Sets `node_max`.
    #[must_use]
    pub fn node_max(mut self, node_max: impl Into<i32>) -> Self {
        self.node_max = Some(node_max.into());
        self
    }

    /// Sets `node_min`.
    #[must_use]
    pub fn node_min(mut self, node_min: impl Into<i32>) -> Self {
        self.node_min = Some(node_min.into());
        self
    }

    /// Sets `walltime_max`.
    #[must_use]
    pub fn walltime_max(mut self, walltime_max: impl Into<String>) -> Self {
        self.walltime_max = Some(walltime_max.into());
        self
    }
}
