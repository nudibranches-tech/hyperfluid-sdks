// this file is @generated
use serde::{Deserialize, Serialize};

/// Count of denials for a resource.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ResourceDenialCount {
    pub count: i64,

    pub resource_path: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ResourceDenialCount {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(count: i64, resource_path: impl Into<String>) -> Self {
        Self {
            count,
            resource_path: resource_path.into(),
            extra: serde_json::Map::new(),
        }
    }
}
