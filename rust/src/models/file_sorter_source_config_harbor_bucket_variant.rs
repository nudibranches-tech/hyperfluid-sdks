// this file is @generated
use serde::{Deserialize, Serialize};

/// ADR-0008 path: resolve via Harbor-scoped HFBucket CRD.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct FileSorterSourceConfigHarborBucketVariant {
    /// HFBucket CRD name (must be Ready)
    pub bucket_name: String,

    /// Optional folder prefix within the bucket
    #[serde(skip_serializing_if = "Option::is_none")]
    pub folder_prefix: Option<String>,

    /// Harbor UUID that owns the bucket
    pub harbor_id: uuid::Uuid,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FileSorterSourceConfigHarborBucketVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(bucket_name: impl Into<String>, harbor_id: uuid::Uuid) -> Self {
        Self {
            bucket_name: bucket_name.into(),
            folder_prefix: None,
            harbor_id,
            r#type: "harbor_bucket".into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `folder_prefix`.
    #[must_use]
    pub fn folder_prefix(mut self, folder_prefix: impl Into<String>) -> Self {
        self.folder_prefix = Some(folder_prefix.into());
        self
    }
}
