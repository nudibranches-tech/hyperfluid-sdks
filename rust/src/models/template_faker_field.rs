// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct TemplateFakerField {
    pub field_type: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub generator: Option<String>,

    pub name: String,

    pub type_name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TemplateFakerField {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        field_type: impl Into<String>,
        name: impl Into<String>,
        type_name: impl Into<String>,
    ) -> Self {
        Self {
            field_type: field_type.into(),
            generator: None,
            name: name.into(),
            type_name: type_name.into(),
            extra: serde_json::Map::new(),
        }
    }
}
