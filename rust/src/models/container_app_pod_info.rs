// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ContainerAppPodInfo {
    /// Name of the container `status_reason`/`status_message` describe, when
    /// it names an init container specifically (e.g. `Init:0/1` surfaces as
    /// "blocked on init container `bootstrap-oidc`" rather than a bare
    /// phase). `None` when the app has no init containers, every init
    /// container has already completed, or the pod is ready.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub blocking_container: Option<String>,

    /// Every container this pod actually has, app container first then init
    /// containers in declared order (`pod_container_names`). The log-picker
    /// UI builds its options from here, not from the CRD's current spec, so
    /// an older or newer pod mid-rollout only ever offers containers it
    /// really has.
    pub containers: Vec<String>,

    /// The main container's image reference as Kubernetes resolved it. May
    /// still be a tag rather than a digest. Empty until the container has
    /// reported a status.
    pub image: String,

    /// The digest this pod is actually running (`sha256:...`), read from the
    /// main container's live status. Absent while the container is still
    /// being created or pulled, or if the reported value carries no digest
    /// at all.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub image_id: Option<String>,

    pub name: String,

    pub phase: String,

    pub ready: bool,

    pub restarts: i32,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub started_at: Option<String>,

    /// True = still starting up (no readiness verdict yet, e.g.
    /// ContainerCreating / PodInitializing); False = container running but
    /// probe actively failing / unready; None when `ready == true`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub starting: Option<bool>,

    /// Longer human-readable explanation (waiting.message / prior-termination
    /// detail / Ready-condition message). None when `ready == true`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub status_message: Option<String>,

    /// Short, machine-ish reason a non-ready instance is unhealthy, e.g.
    /// "ContainerCreating", "CrashLoopBackOff", "ImagePullBackOff",
    /// "ContainersNotReady". None when `ready == true`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub status_reason: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ContainerAppPodInfo {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        containers: Vec<String>,
        image: impl Into<String>,
        name: impl Into<String>,
        phase: impl Into<String>,
        ready: bool,
        restarts: i32,
    ) -> Self {
        Self {
            blocking_container: None,
            containers,
            image: image.into(),
            image_id: None,
            name: name.into(),
            phase: phase.into(),
            ready,
            restarts,
            started_at: None,
            starting: None,
            status_message: None,
            status_reason: None,
            extra: serde_json::Map::new(),
        }
    }
}
