// this file is @generated
use serde::{Deserialize, Serialize};

/// Audit payload for a preview session opened while the organization is in
/// audit mode with `PreviewPosture::Record`.
///
/// The preview forwards arbitrary HTTP and WebSocket traffic to a port the
/// user chose, so its contents are outside every tap this feature installs.
/// What is recordable, and what a reviewer needs, is that the channel was
/// opened at all.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct WorkstationPreviewSessionLog {
    /// Port the preview was authorized for.
    pub port: i32,

    /// See [`WorkstationAgentRequestLog::resource_id`].
    pub resource_id: String,

    /// Lifetime of the capability minted, in seconds. The preview cookie is
    /// the capability and the proxy re-runs no live check, so this is how long
    /// the unrecorded channel stayed open at most.
    pub ttl_seconds: i64,

    pub workstation_id: uuid::Uuid,

    pub workstation_name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl WorkstationPreviewSessionLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        port: i32,
        resource_id: impl Into<String>,
        ttl_seconds: i64,
        workstation_id: uuid::Uuid,
        workstation_name: impl Into<String>,
    ) -> Self {
        Self {
            port,
            resource_id: resource_id.into(),
            ttl_seconds,
            workstation_id,
            workstation_name: workstation_name.into(),
            extra: serde_json::Map::new(),
        }
    }
}
