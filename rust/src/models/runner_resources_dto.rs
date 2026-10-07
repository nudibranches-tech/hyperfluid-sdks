// this file is @generated
use serde::{Deserialize, Serialize};

/// What a flavor resolves to on the pod, as the operator renders it —
/// request = limit on each container, and the data-root PVC size.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct RunnerResourcesDto {
    pub dind_cpu: String,

    pub dind_memory: String,

    /// Docker data root (the Block-mode OCI store PVC).
    pub disk: String,

    pub runner_cpu: String,

    pub runner_memory: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RunnerResourcesDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        dind_cpu: impl Into<String>,
        dind_memory: impl Into<String>,
        disk: impl Into<String>,
        runner_cpu: impl Into<String>,
        runner_memory: impl Into<String>,
    ) -> Self {
        Self {
            dind_cpu: dind_cpu.into(),
            dind_memory: dind_memory.into(),
            disk: disk.into(),
            runner_cpu: runner_cpu.into(),
            runner_memory: runner_memory.into(),
            extra: serde_json::Map::new(),
        }
    }
}
