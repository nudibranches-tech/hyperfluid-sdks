// this file is @generated
use serde::{Deserialize, Serialize};

/// Quantities of your own, inside the platform bounds. Kubernetes quantity
/// strings: CPU as cores (`"2"`) or millicores (`"1500m"`), memory and
/// disk with a binary suffix (`"6Gi"`). Rejected with a 400 naming the
/// bound when outside `custom_bounds`.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct RunnerFlavorDtoCustomVariant {
    /// Runner container CPU; the Docker sidecar gets half.
    pub cpu: String,

    /// Docker data root size (image layers, build cache).
    pub disk: String,

    pub kind: String,

    /// Runner container memory; the Docker sidecar gets the same, so the
    /// pod costs twice this.
    pub memory: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RunnerFlavorDtoCustomVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(cpu: impl Into<String>, disk: impl Into<String>, memory: impl Into<String>) -> Self {
        Self {
            cpu: cpu.into(),
            disk: disk.into(),
            kind: "custom".into(),
            memory: memory.into(),
            extra: serde_json::Map::new(),
        }
    }
}
