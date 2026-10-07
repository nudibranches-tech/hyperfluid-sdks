// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct FixableCounts {
    pub critical: i32,

    pub high: i32,

    pub total: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FixableCounts {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(critical: i32, high: i32, total: i32) -> Self {
        Self {
            critical,
            high,
            total,
            extra: serde_json::Map::new(),
        }
    }
}
