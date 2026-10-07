// this file is @generated
use serde::{Deserialize, Serialize};

/// No ownership markers at all — legacy CRD or created by a tool we
/// don't recognize.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct CrdOwnerUnknownVariant {
    pub kind: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CrdOwnerUnknownVariant {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            kind: "unknown".into(),
            extra: serde_json::Map::new(),
        }
    }
}

/// Sets `kind` to `unknown`.
impl Default for CrdOwnerUnknownVariant {
    fn default() -> Self {
        Self {
            kind: "unknown".into(),
            extra: serde_json::Map::new(),
        }
    }
}
