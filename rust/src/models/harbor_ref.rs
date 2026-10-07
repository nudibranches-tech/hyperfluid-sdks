// this file is @generated
use serde::{Deserialize, Serialize};

/// Reference to the harbor (environment/project) this link belongs to.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct HarborRef {
    /// Name of the harbor.
    pub name: String,

    /// Namespace of the referenced Harbor CR, the organization control plane
    /// `hf-{org}`. The console always sets it; the operator refuses to reconcile
    /// a CR without it.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub namespace: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl HarborRef {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>) -> Self {
        Self {
            name: name.into(),
            namespace: None,
            extra: serde_json::Map::new(),
        }
    }
}
