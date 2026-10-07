// this file is @generated
use serde::{Deserialize, Serialize};

use super::completed_part_info::CompletedPartInfo;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CompleteManagedPostgresqlImportUploadRequestBody {
    pub bucket_name: String,

    /// The `object_key` prepare-upload returned.
    pub object_key: String,

    pub parts: Vec<CompletedPartInfo>,

    pub upload_id: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CompleteManagedPostgresqlImportUploadRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        bucket_name: impl Into<String>,
        object_key: impl Into<String>,
        parts: Vec<CompletedPartInfo>,
        upload_id: impl Into<String>,
    ) -> Self {
        Self {
            bucket_name: bucket_name.into(),
            object_key: object_key.into(),
            parts,
            upload_id: upload_id.into(),
            extra: serde_json::Map::new(),
        }
    }
}
