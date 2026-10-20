// this file is @generated
use serde::{Deserialize, Serialize};

/// Follow the highest tag matching a regex with a `version` named group.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct GitRefTagVariant {
    pub pattern: String,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl GitRefTagVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(pattern: impl Into<String>) -> Self {
        Self {
            pattern: pattern.into(),
            r#type: "Tag".into(),
            extra: serde_json::Map::new(),
        }
    }
}
