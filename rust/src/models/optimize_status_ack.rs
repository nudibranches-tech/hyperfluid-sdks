// this file is @generated
use serde::{Deserialize, Serialize};

/// Whether a report actually moved a row.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct OptimizeStatusAck {
    pub updated: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OptimizeStatusAck {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(updated: bool) -> Self {
        Self {
            updated,
            extra: serde_json::Map::new(),
        }
    }
}
