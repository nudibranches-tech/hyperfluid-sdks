// this file is @generated
use serde::{Deserialize, Serialize};

use super::sha256_hash_deduping_strategy::Sha256HashDedupingStrategy;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct DedupingStrategy {
    #[serde(rename = "Suffix")]
    pub suffix: Sha256HashDedupingStrategy,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DedupingStrategy {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(suffix: Sha256HashDedupingStrategy) -> Self {
        Self {
            suffix,
            extra: serde_json::Map::new(),
        }
    }
}
