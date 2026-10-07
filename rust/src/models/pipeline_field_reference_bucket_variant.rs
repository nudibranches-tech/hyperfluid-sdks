// this file is @generated
use serde::{Deserialize, Serialize};

/// An object-storage bucket, by name — which is how its page is addressed.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct PipelineFieldReferenceBucketVariant {
    pub kind: String,

    pub name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PipelineFieldReferenceBucketVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>) -> Self {
        Self {
            kind: "bucket".into(),
            name: name.into(),
            extra: serde_json::Map::new(),
        }
    }
}
