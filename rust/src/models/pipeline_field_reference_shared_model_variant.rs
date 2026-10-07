// this file is @generated
use serde::{Deserialize, Serialize};

/// A model served by the LLM Gateway, by catalog name.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct PipelineFieldReferenceSharedModelVariant {
    pub kind: String,

    pub name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PipelineFieldReferenceSharedModelVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>) -> Self {
        Self {
            kind: "shared_model".into(),
            name: name.into(),
            extra: serde_json::Map::new(),
        }
    }
}
