// this file is @generated
use serde::{Deserialize, Serialize};

/// Platform defaults an absent environment/run field resolves to at reconcile
/// (ADR-0050 §5) - read straight off `hf_lib_domain_nextflow`'s constants, so
/// this is the single source of truth the frontend's placeholders follow
/// instead of a hand-copied TypeScript duplicate that can drift.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct NextflowDefaultsResponse {
    /// Default head CPU (request and limit).
    pub head_cpu: String,

    /// Default head memory (request and limit).
    pub head_memory: String,

    /// Ceiling on `spec.buckets`.
    pub max_buckets: i32,

    /// Largest accepted environment `config` text, in bytes.
    pub max_config_bytes: i32,

    /// Largest accepted `params` document, in bytes.
    pub max_params_bytes: i32,

    /// Longest accepted run name.
    pub max_run_name_len: i32,

    /// Nextflow release the platform runtime image is built on.
    pub nextflow_version: String,

    /// Default head wall-clock ceiling of a run, in minutes.
    pub run_timeout_minutes: i32,

    /// Default total CPU of the task namespace.
    pub task_cpu: String,

    /// Default `count/pods` ceiling of the task namespace.
    pub task_max_pods: i32,

    /// Default total memory of the task namespace.
    pub task_memory: String,

    /// Default size of the shared work volume (a Kubernetes quantity).
    pub work_volume_size: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl NextflowDefaultsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        head_cpu: impl Into<String>,
        head_memory: impl Into<String>,
        max_buckets: i32,
        max_config_bytes: i32,
        max_params_bytes: i32,
        max_run_name_len: i32,
        nextflow_version: impl Into<String>,
        run_timeout_minutes: i32,
        task_cpu: impl Into<String>,
        task_max_pods: i32,
        task_memory: impl Into<String>,
        work_volume_size: impl Into<String>,
    ) -> Self {
        Self {
            head_cpu: head_cpu.into(),
            head_memory: head_memory.into(),
            max_buckets,
            max_config_bytes,
            max_params_bytes,
            max_run_name_len,
            nextflow_version: nextflow_version.into(),
            run_timeout_minutes,
            task_cpu: task_cpu.into(),
            task_max_pods,
            task_memory: task_memory.into(),
            work_volume_size: work_volume_size.into(),
            extra: serde_json::Map::new(),
        }
    }
}
