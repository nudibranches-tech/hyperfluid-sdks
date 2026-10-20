// this file is @generated
use serde::{Deserialize, Serialize};

/// Follow the head of a branch.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct GitRefBranchVariant {
    pub name: String,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl GitRefBranchVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>) -> Self {
        Self {
            name: name.into(),
            r#type: "Branch".into(),
            extra: serde_json::Map::new(),
        }
    }
}
