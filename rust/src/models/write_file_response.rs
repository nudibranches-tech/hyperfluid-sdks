// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct WriteFileResponse {
    /// sha256 of the freshly written bytes — the client adopts it as its new
    /// precondition token.
    pub hash: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl WriteFileResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(hash: impl Into<String>) -> Self {
        Self {
            hash: hash.into(),
            extra: serde_json::Map::new(),
        }
    }
}
