// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct CheckImageSourceResponse {
    /// The `hyperfluid.nudibranches.tech/check-requested-at` annotation
    /// written on the ContainerApp.
    pub requested_at: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CheckImageSourceResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(requested_at: impl Into<String>) -> Self {
        Self {
            requested_at: requested_at.into(),
            extra: serde_json::Map::new(),
        }
    }
}
