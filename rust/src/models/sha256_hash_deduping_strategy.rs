// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct Sha256HashDedupingStrategy {
    /// Whether to flatten directory structure (true) or preserve it (false)
    pub flatten: bool,

    /// Number of characters from SHA256 hash to use as suffix
    pub length: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl Sha256HashDedupingStrategy {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(flatten: bool, length: i64) -> Self {
        Self {
            flatten,
            length,
            extra: serde_json::Map::new(),
        }
    }
}
