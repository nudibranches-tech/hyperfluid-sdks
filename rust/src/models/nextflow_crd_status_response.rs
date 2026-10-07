// this file is @generated
use serde::{Deserialize, Serialize};

/// Operator-owned runtime state read straight off the `Nextflow` CR status -
/// the fields the console DB does not cache (granted buckets, unresolved
/// allowlists) travel through here.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct NextflowCrdStatusResponse {
    pub granted_buckets: Vec<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub message: Option<String>,

    /// `Pending` | `Provisioning` | `Ready` | `Error` | `Unknown`.
    pub phase: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub runtime_image: Option<String>,

    /// `status.observedGeneration == metadata.generation`. Without it a spec
    /// the operator has not looked at yet and one it has looked at and cannot
    /// satisfy render identically - mirrors `AirflowCrdStatusResponse`.
    pub spec_observed: bool,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub task_namespace: Option<String>,

    pub unresolved_allowlists: Vec<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub work_volume_capacity: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl NextflowCrdStatusResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        granted_buckets: Vec<String>,
        phase: impl Into<String>,
        spec_observed: bool,
        unresolved_allowlists: Vec<String>,
    ) -> Self {
        Self {
            granted_buckets,
            message: None,
            phase: phase.into(),
            runtime_image: None,
            spec_observed,
            task_namespace: None,
            unresolved_allowlists,
            work_volume_capacity: None,
            extra: serde_json::Map::new(),
        }
    }
}
