// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    managed_postgresql_import_compression::ManagedPostgresqlImportCompression,
    managed_postgresql_import_condition::ManagedPostgresqlImportCondition,
    managed_postgresql_import_format::ManagedPostgresqlImportFormat,
    managed_postgresql_import_phase::ManagedPostgresqlImportPhase,
};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ManagedPostgresqlImportCrdResponse {
    pub bucket_name: String,

    pub cluster_name: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub completed_at: Option<String>,

    pub compression: ManagedPostgresqlImportCompression,

    pub conditions: Vec<ManagedPostgresqlImportCondition>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub error: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub error_code: Option<String>,

    pub file_name: String,

    pub format: ManagedPostgresqlImportFormat,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub job_name: Option<String>,

    pub object_key: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub phase: Option<ManagedPostgresqlImportPhase>,

    pub size_bytes: i64,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub started_at: Option<String>,

    pub user_name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ManagedPostgresqlImportCrdResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        bucket_name: impl Into<String>,
        cluster_name: impl Into<String>,
        compression: ManagedPostgresqlImportCompression,
        conditions: Vec<ManagedPostgresqlImportCondition>,
        file_name: impl Into<String>,
        format: ManagedPostgresqlImportFormat,
        object_key: impl Into<String>,
        size_bytes: i64,
        user_name: impl Into<String>,
    ) -> Self {
        Self {
            bucket_name: bucket_name.into(),
            cluster_name: cluster_name.into(),
            completed_at: None,
            compression,
            conditions,
            error: None,
            error_code: None,
            file_name: file_name.into(),
            format,
            job_name: None,
            object_key: object_key.into(),
            phase: None,
            size_bytes,
            started_at: None,
            user_name: user_name.into(),
            extra: serde_json::Map::new(),
        }
    }
}
