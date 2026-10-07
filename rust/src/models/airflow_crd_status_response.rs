// this file is @generated
use serde::{Deserialize, Serialize};

/// Operator-owned runtime state read straight off the `Airflow` CR status —
/// the fields the console DB does not cache (task namespace, network mode,
/// public host) travel through here.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AirflowCrdStatusResponse {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub dag_bucket: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub message: Option<String>,

    /// `ingress` or `httproute`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub network_mode: Option<String>,

    /// `Pending` | `Provisioning` | `Running` | `Sleeping` | `Error` | `Unknown`.
    pub phase: String,

    /// Composed public hostname (`<label>.af.<base>`), identical in both
    /// network modes.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub public_host: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub service_account: Option<String>,

    /// `status.observedGeneration == metadata.generation`. Without it a spec
    /// the operator has not looked at yet and one it has looked at and cannot
    /// satisfy render identically, and a `waitReady`-style poller cannot tell
    /// a pre-patch read of `phase`/`message` from a converged one — mirrors
    /// `AirflowConnectionResponse::spec_observed` for the same reason.
    pub spec_observed: bool,

    /// Dedicated namespace the environment's task pods run in.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub task_namespace: Option<String>,

    /// Names from `egress.allowlists` the operator's last reconcile could not
    /// resolve to an `EgressAllowlist` of this Harbor. Empty is the healthy
    /// case; a name here reaches the task policy as nothing at all.
    pub unresolved_allowlists: Vec<String>,

    /// Public https URL of the UI; absent until the route is actually serving.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub web_url: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AirflowCrdStatusResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        phase: impl Into<String>,
        spec_observed: bool,
        unresolved_allowlists: Vec<String>,
    ) -> Self {
        Self {
            dag_bucket: None,
            message: None,
            network_mode: None,
            phase: phase.into(),
            public_host: None,
            service_account: None,
            spec_observed,
            task_namespace: None,
            unresolved_allowlists,
            web_url: None,
            extra: serde_json::Map::new(),
        }
    }
}
