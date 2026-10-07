// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct RunnerFlavorDtoLVariant {
    pub kind: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RunnerFlavorDtoLVariant {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            kind: "l".into(),
            extra: serde_json::Map::new(),
        }
    }
}

/// Sets `kind` to `l`.
impl Default for RunnerFlavorDtoLVariant {
    fn default() -> Self {
        Self {
            kind: "l".into(),
            extra: serde_json::Map::new(),
        }
    }
}
