// this file is @generated
use serde::{Deserialize, Serialize};

/// Response for user context.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct UserContextResponse {
    /// Maps attribute names to the provider name that supplied them.
    pub attribute_sources: std::collections::HashMap<String, String>,

    pub attributes: serde_json::Value,

    pub user_id: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UserContextResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        attribute_sources: std::collections::HashMap<String, String>,
        attributes: serde_json::Value,
        user_id: impl Into<String>,
    ) -> Self {
        Self {
            attribute_sources,
            attributes,
            user_id: user_id.into(),
            extra: serde_json::Map::new(),
        }
    }
}
