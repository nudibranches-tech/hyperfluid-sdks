// this file is @generated
use serde::{Deserialize, Serialize};

use super::image_source_error::ImageSourceError;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct TestGitCredentialResponse {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub error: Option<ImageSourceError>,

    pub ok: bool,

    /// Repositories the token can read.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub repository_count: Option<i64>,

    /// More repositories exist than were counted.
    pub truncated: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TestGitCredentialResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(ok: bool, truncated: bool) -> Self {
        Self {
            error: None,
            ok,
            repository_count: None,
            truncated,
            extra: serde_json::Map::new(),
        }
    }
}
