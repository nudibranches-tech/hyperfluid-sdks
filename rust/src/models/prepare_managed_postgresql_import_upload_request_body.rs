// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct PrepareManagedPostgresqlImportUploadRequestBody {
    /// One of the instance's harbor's buckets, where the file is staged.
    pub bucket_name: String,

    /// Name of the file being uploaded. Sanitised server-side: the returned
    /// `file_name` is what the object key actually carries.
    pub file_name: String,

    /// Exact size of the file in bytes (at most 2 GiB). Decides between a
    /// single PUT and a multipart upload.
    pub size_bytes: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PrepareManagedPostgresqlImportUploadRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        bucket_name: impl Into<String>,
        file_name: impl Into<String>,
        size_bytes: i64,
    ) -> Self {
        Self {
            bucket_name: bucket_name.into(),
            file_name: file_name.into(),
            size_bytes,
            extra: serde_json::Map::new(),
        }
    }
}
