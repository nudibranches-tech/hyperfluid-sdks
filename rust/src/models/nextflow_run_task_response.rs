// this file is @generated
use serde::{Deserialize, Serialize};

/// One task pod of a `NextflowRun` - a pod `nf-k8s` created for one process
/// invocation, labelled with the run (ADR-0050 §3).
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct NextflowRunTaskResponse {
    /// Exit status of the task's container, once it has terminated.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub exit_code: Option<i32>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub finished_at: Option<chrono::DateTime<chrono::Utc>>,

    /// Termination message, same fallback as `reason` (for `Unschedulable`,
    /// the scheduler's own message), capped at [`MAX_TASK_MESSAGE_BYTES`].
    #[serde(skip_serializing_if = "Option::is_none")]
    pub message: Option<String>,

    pub name: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub node: Option<String>,

    /// Pod phase, or `Terminating` while a deletion is pending.
    pub phase: String,

    /// `nextflow.io/processName`, when the pod carries it.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub process: Option<String>,

    /// Brief termination reason (`OOMKilled`, `Error`, …) from the
    /// container's own terminated state, or - when the container never ran
    /// at all - from the pod's own status (`DeadlineExceeded`, `Evicted`).
    /// A Pending pod the scheduler cannot place reports `Unschedulable`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub reason: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub started_at: Option<chrono::DateTime<chrono::Utc>>,

    /// `nextflow.io/taskName`, when the pod carries it.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub task_name: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl NextflowRunTaskResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>, phase: impl Into<String>) -> Self {
        Self {
            exit_code: None,
            finished_at: None,
            message: None,
            name: name.into(),
            node: None,
            phase: phase.into(),
            process: None,
            reason: None,
            started_at: None,
            task_name: None,
            extra: serde_json::Map::new(),
        }
    }
}
