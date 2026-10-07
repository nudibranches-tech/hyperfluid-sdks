// this file is @generated
use serde::{Deserialize, Serialize};

/// One attribute to add.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct AddServiceAccountAttributeRequest {
    /// Attribute in `namespace::value` format, e.g. `region::occitanie`.
    pub attribute: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AddServiceAccountAttributeRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(attribute: impl Into<String>) -> Self {
        Self {
            attribute: attribute.into(),
            extra: serde_json::Map::new(),
        }
    }
}
