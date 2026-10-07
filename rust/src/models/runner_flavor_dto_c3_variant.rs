// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct RunnerFlavorDtoC3Variant {
    pub kind: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RunnerFlavorDtoC3Variant {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            kind: "c3".into(),
            extra: serde_json::Map::new(),
        }
    }
}

/// Sets `kind` to `c3`.
impl Default for RunnerFlavorDtoC3Variant {
    fn default() -> Self {
        Self {
            kind: "c3".into(),
            extra: serde_json::Map::new(),
        }
    }
}
