// this file is @generated
use serde::{Deserialize, Serialize};

/// Stamped with `source=ui`. Deleting from the UI is the normal path.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct CrdOwnerUiVariant {
    pub kind: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CrdOwnerUiVariant {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            kind: "ui".into(),
            extra: serde_json::Map::new(),
        }
    }
}

/// Sets `kind` to `ui`.
impl Default for CrdOwnerUiVariant {
    fn default() -> Self {
        Self {
            kind: "ui".into(),
            extra: serde_json::Map::new(),
        }
    }
}
