// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    managed_postgresql_import_compression::ManagedPostgresqlImportCompression,
    managed_postgresql_import_format::ManagedPostgresqlImportFormat,
    managed_postgresql_import_phase::ManagedPostgresqlImportPhase,
};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ManagedPostgresqlImportResponse {
    pub bucket_name: String,

    pub compression: ManagedPostgresqlImportCompression,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub conditions: Option<serde_json::Value>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub db_username: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub error: Option<String>,

    /// Stable machine-readable failure code, for clients to translate.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub error_code: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub etag: Option<String>,

    pub file_name: String,

    pub format: ManagedPostgresqlImportFormat,

    pub harbor_id: uuid::Uuid,

    pub id: uuid::Uuid,

    pub managed_postgresql_id: uuid::Uuid,

    /// The `ManagedPostgreSQLUser` the import runs as; null once that user
    /// has been deleted (`db_username` still names the role).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub managed_postgresql_user_id: Option<uuid::Uuid>,

    pub name: String,

    pub object_key: String,

    pub organization_id: uuid::Uuid,

    pub phase: ManagedPostgresqlImportPhase,

    pub size_bytes: i64,

    pub slug: String,

    /// When the staged object was removed from the bucket.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub source_deleted_at: Option<chrono::DateTime<chrono::Utc>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub started_at: Option<chrono::DateTime<chrono::Utc>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub stopped_at: Option<chrono::DateTime<chrono::Utc>>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ManagedPostgresqlImportResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        bucket_name: impl Into<String>,
        compression: ManagedPostgresqlImportCompression,
        created_at: chrono::DateTime<chrono::Utc>,
        db_username: impl Into<String>,
        file_name: impl Into<String>,
        format: ManagedPostgresqlImportFormat,
        harbor_id: uuid::Uuid,
        id: uuid::Uuid,
        managed_postgresql_id: uuid::Uuid,
        name: impl Into<String>,
        object_key: impl Into<String>,
        organization_id: uuid::Uuid,
        phase: ManagedPostgresqlImportPhase,
        size_bytes: i64,
        slug: impl Into<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            bucket_name: bucket_name.into(),
            compression,
            conditions: None,
            created_at,
            db_username: db_username.into(),
            error: None,
            error_code: None,
            etag: None,
            file_name: file_name.into(),
            format,
            harbor_id,
            id,
            managed_postgresql_id,
            managed_postgresql_user_id: None,
            name: name.into(),
            object_key: object_key.into(),
            organization_id,
            phase,
            size_bytes,
            slug: slug.into(),
            source_deleted_at: None,
            started_at: None,
            stopped_at: None,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}
