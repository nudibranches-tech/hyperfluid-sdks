// this file is @generated
use serde::{Deserialize, Serialize};

use super::template_faker_field::TemplateFakerField;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct FakerTableTemplate {
    pub fields: Vec<TemplateFakerField>,

    pub name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FakerTableTemplate {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(fields: Vec<TemplateFakerField>, name: impl Into<String>) -> Self {
        Self {
            fields,
            name: name.into(),
            extra: serde_json::Map::new(),
        }
    }
}
