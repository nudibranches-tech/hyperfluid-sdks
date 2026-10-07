// this file is @generated
use serde::{Deserialize, Serialize};

/// Information about a completed part, used when finalizing multipart upload
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CompletedPartInfo {
    /// ETag returned by S3 after uploading the part
    pub e_tag: String,

    /// Part number (1-indexed as per S3 API)
    pub part_number: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CompletedPartInfo {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(e_tag: impl Into<String>, part_number: i32) -> Self {
        Self {
            e_tag: e_tag.into(),
            part_number,
            extra: serde_json::Map::new(),
        }
    }
}
