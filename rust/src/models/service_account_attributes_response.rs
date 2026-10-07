// this file is @generated
use serde::{Deserialize, Serialize};

/// The attributes an account holds, in `namespace::value` form.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ServiceAccountAttributesResponse {
    pub attributes: Vec<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ServiceAccountAttributesResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(attributes: Vec<String>) -> Self {
        Self {
            attributes,
            extra: serde_json::Map::new(),
        }
    }
}
