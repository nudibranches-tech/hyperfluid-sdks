// this file is @generated
use serde::{Deserialize, Serialize};

/// Column definition for table creation
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct IcebergColumnDefinition {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub comment: Option<String>,

    pub data_type: String,

    pub name: String,

    pub nullable: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl IcebergColumnDefinition {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data_type: impl Into<String>, name: impl Into<String>, nullable: bool) -> Self {
        Self {
            comment: None,
            data_type: data_type.into(),
            name: name.into(),
            nullable,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `comment`.
    #[must_use]
    pub fn comment(mut self, comment: impl Into<String>) -> Self {
        self.comment = Some(comment.into());
        self
    }
}
