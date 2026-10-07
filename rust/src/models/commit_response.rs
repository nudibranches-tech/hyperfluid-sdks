// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct CommitResponse {
    pub sha: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CommitResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(sha: impl Into<String>) -> Self {
        Self {
            sha: sha.into(),
            extra: serde_json::Map::new(),
        }
    }
}
