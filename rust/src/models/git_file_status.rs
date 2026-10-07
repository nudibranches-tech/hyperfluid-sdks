// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct GitFileStatus {
    /// Repo-relative path.
    pub path: String,

    /// Two-char porcelain status (e.g. " M", "A ", "??").
    pub status: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl GitFileStatus {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(path: impl Into<String>, status: impl Into<String>) -> Self {
        Self {
            path: path.into(),
            status: status.into(),
            extra: serde_json::Map::new(),
        }
    }
}
