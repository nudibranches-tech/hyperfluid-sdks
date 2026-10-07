// this file is @generated
use serde::{Deserialize, Serialize};

/// Static label - fixed category path
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct LabelTypeStaticVariant {
    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl LabelTypeStaticVariant {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            r#type: "static".into(),
            extra: serde_json::Map::new(),
        }
    }
}

/// Sets `type` to `static`.
impl Default for LabelTypeStaticVariant {
    fn default() -> Self {
        Self {
            r#type: "static".into(),
            extra: serde_json::Map::new(),
        }
    }
}
