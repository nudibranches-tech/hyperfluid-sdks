// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ContainerAppPodInfo {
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
        image: impl Into<String>,
        name: impl Into<String>,
        phase: impl Into<String>,
        ready: bool,
        restarts: i32,
    ) -> Self {
        Self {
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
