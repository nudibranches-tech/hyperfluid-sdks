// this file is @generated
use serde::{Deserialize, Serialize};

/// Where a `ContainerApp` serves its Prometheus metrics.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct ContainerAppMetrics {
    /// HTTP path of the metrics endpoint. Absent means `/metrics`; the default
    /// is resolved by the operator at reconcile time and never written into the
    /// spec, so it can change without leaving existing apps frozen on the old
    /// value. Must start with `/` and contain no whitespace.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub path: Option<String>,

    /// Name of the `network.ports` entry serving the metrics endpoint
    /// (e.g. `metrics`). Must be a declared port; the operator resolves it to
    /// the container port number.
    pub port: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ContainerAppMetrics {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(port: impl Into<String>) -> Self {
        Self {
            path: None,
            port: port.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `path`.
    #[must_use]
    pub fn path(mut self, path: impl Into<String>) -> Self {
        self.path = Some(path.into());
        self
    }
}
