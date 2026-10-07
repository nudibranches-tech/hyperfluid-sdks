// this file is @generated
use serde::{Deserialize, Serialize};

use super::multipart_part_url::MultipartPartUrl;

/// Multipart upload for large files.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct PrepareArchiveImportResponseMultipartVariant {
    pub bucket: String,

    pub file_path: String,

    pub key: String,

    pub part_size: i64,

    pub part_urls: Vec<MultipartPartUrl>,

    pub upload_id: String,

    pub upload_type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PrepareArchiveImportResponseMultipartVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        bucket: impl Into<String>,
        file_path: impl Into<String>,
        key: impl Into<String>,
        part_size: i64,
        part_urls: Vec<MultipartPartUrl>,
        upload_id: impl Into<String>,
    ) -> Self {
        Self {
            bucket: bucket.into(),
            file_path: file_path.into(),
            key: key.into(),
            part_size,
            part_urls,
            upload_id: upload_id.into(),
            upload_type: "multipart".into(),
            extra: serde_json::Map::new(),
        }
    }
}
