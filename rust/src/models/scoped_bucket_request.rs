// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct ScopedBucketRequest {
    pub bucket: String,

    /// Object-key prefixes the key is confined to within `bucket`. Empty means
    /// the whole bucket. One grant set is written per prefix.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub prefixes: Option<Vec<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ScopedBucketRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(bucket: impl Into<String>) -> Self {
        Self {
            bucket: bucket.into(),
            prefixes: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `prefixes`.
    #[must_use]
    pub fn prefixes(mut self, prefixes: impl Into<Vec<String>>) -> Self {
        self.prefixes = Some(prefixes.into());
        self
    }
}
