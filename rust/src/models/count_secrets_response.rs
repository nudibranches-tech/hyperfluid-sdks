// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct CountSecretsResponse {
    pub count: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CountSecretsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(count: i64) -> Self {
        Self {
            count,
            extra: serde_json::Map::new(),
        }
    }
}
