// this file is @generated
use serde::{Deserialize, Serialize};

/// Replaces the account's whole attribute set.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct SetServiceAccountAttributesRequest {
    /// Attributes in `namespace::value` format.
    /// Example: `["region::occitanie", "department::sales"]`
    pub attributes: Vec<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SetServiceAccountAttributesRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(attributes: Vec<String>) -> Self {
        Self {
            attributes,
            extra: serde_json::Map::new(),
        }
    }
}
