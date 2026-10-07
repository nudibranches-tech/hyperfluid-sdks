// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateFakerTableRequest {
    pub name: String,

    pub sql_request: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateFakerTableRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>, sql_request: impl Into<String>) -> Self {
        Self {
            name: name.into(),
            sql_request: sql_request.into(),
            extra: serde_json::Map::new(),
        }
    }
}
