// this file is @generated
use serde::{Deserialize, Serialize};

/// Response containing a list of user attributes.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ListUserAttributesResponse {
    /// List of attributes in `namespace::value` format.
    pub attributes: Vec<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ListUserAttributesResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(attributes: Vec<String>) -> Self {
        Self {
            attributes,
            extra: serde_json::Map::new(),
        }
    }
}
