// this file is @generated
use serde::{Deserialize, Serialize};

/// Request to add a single attribute to a user.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct AddUserAttributeRequest {
    /// Attribute in `namespace::value` format.
    /// Example: `"region::occitanie"`
    pub attribute: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AddUserAttributeRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(attribute: impl Into<String>) -> Self {
        Self {
            attribute: attribute.into(),
            extra: serde_json::Map::new(),
        }
    }
}
