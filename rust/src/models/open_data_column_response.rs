// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct OpenDataColumnResponse {
    pub description: String,

    pub name: String,

    pub trino_type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OpenDataColumnResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        description: impl Into<String>,
        name: impl Into<String>,
        trino_type: impl Into<String>,
    ) -> Self {
        Self {
            description: description.into(),
            name: name.into(),
            trino_type: trino_type.into(),
            extra: serde_json::Map::new(),
        }
    }
}
