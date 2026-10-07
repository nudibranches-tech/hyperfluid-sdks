// this file is @generated
use serde::{Deserialize, Serialize};

use super::managed_postgresql_import_upload::ManagedPostgresqlImportUpload;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct PrepareManagedPostgresqlImportUploadResponse {
    pub bucket_name: String,

    /// When the upload URLs stop working.
    pub expires_at: chrono::DateTime<chrono::Utc>,

    /// The sanitised file name the key ends with.
    pub file_name: String,

    /// Key to pass as `object_key` when creating the import.
    pub object_key: String,

    pub upload: ManagedPostgresqlImportUpload,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PrepareManagedPostgresqlImportUploadResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        bucket_name: impl Into<String>,
        expires_at: chrono::DateTime<chrono::Utc>,
        file_name: impl Into<String>,
        object_key: impl Into<String>,
        upload: ManagedPostgresqlImportUpload,
    ) -> Self {
        Self {
            bucket_name: bucket_name.into(),
            expires_at,
            file_name: file_name.into(),
            object_key: object_key.into(),
            upload,
            extra: serde_json::Map::new(),
        }
    }
}
