// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ArchiveDownloadResponse {
    pub expires_in_seconds: i64,

    pub url: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ArchiveDownloadResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(expires_in_seconds: i64, url: impl Into<String>) -> Self {
        Self {
            expires_in_seconds,
            url: url.into(),
            extra: serde_json::Map::new(),
        }
    }
}
