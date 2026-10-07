// this file is @generated
use serde::{Deserialize, Serialize};

use super::multipart_part_url::MultipartPartUrl;

/// `PUT` each `part_size` slice to its part URL, then call
/// complete-multipart with the returned ETags (or abort-multipart).
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ManagedPostgresqlImportUploadMultipartVariant {
    pub part_size: i64,

    pub part_urls: Vec<MultipartPartUrl>,

    pub upload_id: String,

    pub upload_type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ManagedPostgresqlImportUploadMultipartVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        part_size: i64,
        part_urls: Vec<MultipartPartUrl>,
        upload_id: impl Into<String>,
    ) -> Self {
        Self {
            part_size,
            part_urls,
            upload_id: upload_id.into(),
            upload_type: "multipart".into(),
            extra: serde_json::Map::new(),
        }
    }
}
