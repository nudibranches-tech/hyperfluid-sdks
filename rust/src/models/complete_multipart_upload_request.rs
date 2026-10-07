// this file is @generated
use serde::{Deserialize, Serialize};

use super::completed_part_info::CompletedPartInfo;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CompleteMultipartUploadRequest {
    /// Staging bucket (same Harbor) holding the parts.
    pub bucket: String,

    pub key: String,

    pub parts: Vec<CompletedPartInfo>,

    pub upload_id: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CompleteMultipartUploadRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        bucket: impl Into<String>,
        key: impl Into<String>,
        parts: Vec<CompletedPartInfo>,
        upload_id: impl Into<String>,
    ) -> Self {
        Self {
            bucket: bucket.into(),
            key: key.into(),
            parts,
            upload_id: upload_id.into(),
            extra: serde_json::Map::new(),
        }
    }
}
