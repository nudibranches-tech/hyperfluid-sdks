// this file is @generated
use serde::{Deserialize, Serialize};

/// A single base image the picker may offer: vetted and not retired.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct VettedBaseResponse {
    /// Fully-qualified image reference.
    pub image: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VettedBaseResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(image: impl Into<String>) -> Self {
        Self {
            image: image.into(),
            extra: serde_json::Map::new(),
        }
    }
}
