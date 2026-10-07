// this file is @generated
use serde::{Deserialize, Serialize};

/// A `(port, protocol)` pair a link opens on its target. `protocol` is the L4
/// protocol spelled as Kubernetes does — `TCP`, `UDP`, or `SCTP`.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct ServiceLinkPort {
    pub port: i32,

    pub protocol: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ServiceLinkPort {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(port: i32, protocol: impl Into<String>) -> Self {
        Self {
            port,
            protocol: protocol.into(),
            extra: serde_json::Map::new(),
        }
    }
}
