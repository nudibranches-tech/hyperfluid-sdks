// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    archive_file_type::ArchiveFileType, archive_operation_status::ArchiveOperationStatus,
    archive_operation_type::ArchiveOperationType, deduping_strategy::DedupingStrategy,
};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct BucketArchiveOperation {
    /// The bucket the operation acts on: export source / import target.
    pub bucket_name: String,

    pub created_at: chrono::DateTime<chrono::Utc>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub deduping_strategy: Option<DedupingStrategy>,

    /// The staging bucket holding the archive object: export destination / import source.
    pub destination_bucket_name: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub error_message: Option<String>,

    /// The name of the archive file
    pub file_name: String,

    /// The path of the archive file
    #[serde(skip_serializing_if = "Option::is_none")]
    pub file_path: Option<String>,

    /// The size of the archive file
    #[serde(skip_serializing_if = "Option::is_none")]
    pub file_size: Option<i64>,

    pub file_type: ArchiveFileType,

    /// The Harbor owning both the operated bucket and the staging bucket.
    pub harbor_id: uuid::Uuid,

    pub id: uuid::Uuid,

    pub operation_type: ArchiveOperationType,

    pub organization_id: uuid::Uuid,

    /// If the operation is an import, the prefix to add to all files when extracting the archive
    /// If the operation is an export, the prefix to filter which files to include in the export (only files matching this prefix will be exported)
    #[serde(skip_serializing_if = "Option::is_none")]
    pub prefix: Option<String>,

    pub status: ArchiveOperationStatus,

    /// Whether to strip the prefix from file paths when creating the archive (export only)
    pub strip_prefix: bool,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BucketArchiveOperation {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        bucket_name: impl Into<String>,
        created_at: chrono::DateTime<chrono::Utc>,
        destination_bucket_name: impl Into<String>,
        file_name: impl Into<String>,
        file_type: ArchiveFileType,
        harbor_id: uuid::Uuid,
        id: uuid::Uuid,
        operation_type: ArchiveOperationType,
        organization_id: uuid::Uuid,
        status: ArchiveOperationStatus,
        strip_prefix: bool,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            bucket_name: bucket_name.into(),
            created_at,
            deduping_strategy: None,
            destination_bucket_name: destination_bucket_name.into(),
            error_message: None,
            file_name: file_name.into(),
            file_path: None,
            file_size: None,
            file_type,
            harbor_id,
            id,
            operation_type,
            organization_id,
            prefix: None,
            status,
            strip_prefix,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}
