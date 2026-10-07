// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct UploadManagedPostgresqlImportResponse {
    pub bucket_name: String,

    /// ETag of the stored object.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub etag: Option<String>,

    /// The sanitised file name the key ends with.
    pub file_name: String,

    /// Key to pass as `object_key` when creating the import.
    pub object_key: String,

    /// Bytes written, equal to the declared `size_bytes`.
    pub size_bytes: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UploadManagedPostgresqlImportResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        bucket_name: impl Into<String>,
        file_name: impl Into<String>,
        object_key: impl Into<String>,
        size_bytes: i64,
    ) -> Self {
        Self {
            bucket_name: bucket_name.into(),
            etag: None,
            file_name: file_name.into(),
            object_key: object_key.into(),
            size_bytes,
            extra: serde_json::Map::new(),
        }
    }
}
