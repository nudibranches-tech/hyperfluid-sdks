// this file is @generated
use serde::{Deserialize, Serialize};

/// One `(digest, image_ref)` pair, the minimal image identity a workload row
/// lists.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ImageRef {
    pub digest: String,

    pub image_ref: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ImageRef {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(digest: impl Into<String>, image_ref: impl Into<String>) -> Self {
        Self {
            digest: digest.into(),
            image_ref: image_ref.into(),
            extra: serde_json::Map::new(),
        }
    }
}
