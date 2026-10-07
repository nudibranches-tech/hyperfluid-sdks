// this file is @generated
use serde::{Deserialize, Serialize};

use super::{service_link_port::ServiceLinkPort, workload_kind::WorkloadKind};

/// A ServiceLink edge, as surfaced on a workload's declared network view.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct DeclaredLink {
    pub name: String,

    pub peer_kind: WorkloadKind,

    pub peer_name: String,

    pub ports: Vec<ServiceLinkPort>,

    pub ready: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DeclaredLink {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        name: impl Into<String>,
        peer_kind: WorkloadKind,
        peer_name: impl Into<String>,
        ports: Vec<ServiceLinkPort>,
        ready: bool,
    ) -> Self {
        Self {
            name: name.into(),
            peer_kind,
            peer_name: peer_name.into(),
            ports,
            ready,
            extra: serde_json::Map::new(),
        }
    }
}
