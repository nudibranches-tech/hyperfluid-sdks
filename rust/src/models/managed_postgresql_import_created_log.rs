// this file is @generated
use serde::{Deserialize, Serialize};

/// Audit payload for an import started into a managed PostgreSQL instance.
/// The actor is the enclosing request's `oauth_id`.
///
/// Identifies what was loaded and as whom; never the object's contents or a
/// presigned URL.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ManagedPostgresqlImportCreatedLog {
    pub bucket_name: String,

    /// `none` or `gzip`.
    pub compression: String,

    /// PostgreSQL role the import runs as.
    pub db_username: String,

    /// `plain`, `custom` or `tar`.
    pub format: String,

    pub import_id: uuid::Uuid,

    pub managed_postgresql_id: uuid::Uuid,

    pub object_key: String,

    /// `<harbor_slug>/<managed_postgresql_id>/<import_id>`, the import's HRN
    /// path, named `resource_id` so the audit-log API's existing
    /// `event->'data'->>'resource_id'` filter reaches this event.
    pub resource_id: String,

    pub size_bytes: i64,

    /// Database the import writes into.
    pub target_database: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ManagedPostgresqlImportCreatedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        bucket_name: impl Into<String>,
        compression: impl Into<String>,
        db_username: impl Into<String>,
        format: impl Into<String>,
        import_id: uuid::Uuid,
        managed_postgresql_id: uuid::Uuid,
        object_key: impl Into<String>,
        resource_id: impl Into<String>,
        size_bytes: i64,
        target_database: impl Into<String>,
    ) -> Self {
        Self {
            bucket_name: bucket_name.into(),
            compression: compression.into(),
            db_username: db_username.into(),
            format: format.into(),
            import_id,
            managed_postgresql_id,
            object_key: object_key.into(),
            resource_id: resource_id.into(),
            size_bytes,
            target_database: target_database.into(),
            extra: serde_json::Map::new(),
        }
    }
}
