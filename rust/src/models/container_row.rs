// this file is @generated
use serde::{Deserialize, Serialize};

/// A single scanned container in a `WorkloadDetail`.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ContainerRow {
    pub container: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub image_digest: Option<String>,

    pub image_ref: String,

    pub init_container: bool,

    /// Platform machinery rather than the organization's own container.
    /// Always `false` in an organization-facing response (those rows are
    /// filtered out, see [`Audience`]); the cockpit renders it as a badge.
    pub internal: bool,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub last_termination_exit_code: Option<i32>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub last_termination_reason: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub node: Option<String>,

    pub pod: String,

    pub pod_phase: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub pod_reason: Option<String>,

    pub ready: bool,

    pub restart_count: i32,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub runtime_class: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub waiting_reason: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ContainerRow {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        container: impl Into<String>,
        image_ref: impl Into<String>,
        init_container: bool,
        internal: bool,
        pod: impl Into<String>,
        pod_phase: impl Into<String>,
        ready: bool,
        restart_count: i32,
    ) -> Self {
        Self {
            container: container.into(),
            image_digest: None,
            image_ref: image_ref.into(),
            init_container,
            internal,
            last_termination_exit_code: None,
            last_termination_reason: None,
            node: None,
            pod: pod.into(),
            pod_phase: pod_phase.into(),
            pod_reason: None,
            ready,
            restart_count,
            runtime_class: None,
            waiting_reason: None,
            extra: serde_json::Map::new(),
        }
    }
}
