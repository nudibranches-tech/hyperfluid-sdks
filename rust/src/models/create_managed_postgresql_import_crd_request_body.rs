// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    managed_postgresql_import_compression::ManagedPostgresqlImportCompression,
    managed_postgresql_import_format::ManagedPostgresqlImportFormat,
};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateManagedPostgresqlImportCrdRequestBody {
    /// Bucket the file was staged in (one of the instance's harbor's).
    pub bucket_name: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub compression: Option<ManagedPostgresqlImportCompression>,

    pub format: ManagedPostgresqlImportFormat,

    /// The database user the import runs as. Must be a Ready `editor` of this
    /// instance: every object the import creates is owned by that role.
    pub managed_postgresql_user_id: uuid::Uuid,

    /// The `object_key` prepare-upload returned.
    pub object_key: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateManagedPostgresqlImportCrdRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        bucket_name: impl Into<String>,
        format: ManagedPostgresqlImportFormat,
        managed_postgresql_user_id: uuid::Uuid,
        object_key: impl Into<String>,
    ) -> Self {
        Self {
            bucket_name: bucket_name.into(),
            compression: None,
            format,
            managed_postgresql_user_id,
            object_key: object_key.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `compression`.
    #[must_use]
    pub fn compression(
        mut self,
        compression: impl Into<ManagedPostgresqlImportCompression>,
    ) -> Self {
        self.compression = Some(compression.into());
        self
    }
}
