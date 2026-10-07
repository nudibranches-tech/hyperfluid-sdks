// this file is @generated
use serde::{Deserialize, Serialize};

/// Entry for a single user's attributes.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct UserAttributesEntry {
    /// List of attributes in `namespace::value` format.
    pub attributes: Vec<String>,

    /// User ID.
    pub user_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UserAttributesEntry {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(attributes: Vec<String>, user_id: uuid::Uuid) -> Self {
        Self {
            attributes,
            user_id,
            extra: serde_json::Map::new(),
        }
    }
}
