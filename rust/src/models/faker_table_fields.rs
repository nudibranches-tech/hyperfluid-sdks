// this file is @generated
use serde::{Deserialize, Serialize};

use super::faker_table_field_options::FakerTableFieldOptions;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct FakerTableFields {
    pub field_type: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub generator: Option<String>,

    pub name: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub options: Option<FakerTableFieldOptions>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FakerTableFields {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(field_type: impl Into<String>, name: impl Into<String>) -> Self {
        Self {
            field_type: field_type.into(),
            generator: None,
            name: name.into(),
            options: None,
            extra: serde_json::Map::new(),
        }
    }
}
