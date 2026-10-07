// this file is @generated
use serde::{Deserialize, Serialize};

/// Resource requests for the model serving instance.
#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ModelResources {
    /// CPU request (e.g. "2", "4")
    #[serde(skip_serializing_if = "Option::is_none")]
    pub cpu: Option<String>,

    /// Number of GPUs (0 for CPU-only)
    #[serde(skip_serializing_if = "Option::is_none")]
    pub gpu: Option<i32>,

    /// Memory request (e.g. "8Gi", "16Gi")
    #[serde(skip_serializing_if = "Option::is_none")]
    pub memory: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ModelResources {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            cpu: None,
            gpu: None,
            memory: None,
            extra: serde_json::Map::new(),
        }
    }
}
