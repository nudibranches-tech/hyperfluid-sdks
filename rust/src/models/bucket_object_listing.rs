// this file is @generated
use serde::{Deserialize, Serialize};

use super::bucket_object::BucketObject;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct BucketObjectListing {
    /// Folder-like prefixes returned when listing with `delimiter=/`.
    pub common_prefixes: Vec<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub continuation_token: Option<String>,

    pub is_truncated: bool,

    pub objects: Vec<BucketObject>,

    pub prefix: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BucketObjectListing {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        common_prefixes: Vec<String>,
        is_truncated: bool,
        objects: Vec<BucketObject>,
        prefix: impl Into<String>,
    ) -> Self {
        Self {
            common_prefixes,
            continuation_token: None,
            is_truncated,
            objects,
            prefix: prefix.into(),
            extra: serde_json::Map::new(),
        }
    }
}
