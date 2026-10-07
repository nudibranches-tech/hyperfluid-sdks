// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct BucketObject {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub etag: Option<String>,

    pub key: String,

    pub last_modified: String,

    pub size: i64,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub storage_class: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BucketObject {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(key: impl Into<String>, last_modified: impl Into<String>, size: i64) -> Self {
        Self {
            etag: None,
            key: key.into(),
            last_modified: last_modified.into(),
            size,
            storage_class: None,
            extra: serde_json::Map::new(),
        }
    }
}
