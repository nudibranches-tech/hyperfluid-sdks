// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct RunnerFlavorDtoSVariant {
    pub kind: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RunnerFlavorDtoSVariant {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            kind: "s".into(),
            extra: serde_json::Map::new(),
        }
    }
}

/// Sets `kind` to `s`.
impl Default for RunnerFlavorDtoSVariant {
    fn default() -> Self {
        Self {
            kind: "s".into(),
            extra: serde_json::Map::new(),
        }
    }
}
