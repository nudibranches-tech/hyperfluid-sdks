// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct RunnerFlavorDtoC8Variant {
    pub kind: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RunnerFlavorDtoC8Variant {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            kind: "c8".into(),
            extra: serde_json::Map::new(),
        }
    }
}

/// Sets `kind` to `c8`.
impl Default for RunnerFlavorDtoC8Variant {
    fn default() -> Self {
        Self {
            kind: "c8".into(),
            extra: serde_json::Map::new(),
        }
    }
}
