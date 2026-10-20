// this file is @generated
use serde::{Deserialize, Serialize};

/// ADR-0008 path: resolve via Harbor-scoped HFBucket CRD.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CopyS3SourceConfigHarborBucketVariant {
    /// HFBucket CRD name (must be Ready)
    pub bucket_name: String,

    /// Harbor UUID that owns the bucket
    pub harbor_id: uuid::Uuid,

    /// Optional prefix to filter source files (stripped during copy)
    #[serde(skip_serializing_if = "Option::is_none")]
    pub source_prefix: Option<String>,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CopyS3SourceConfigHarborBucketVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(bucket_name: impl Into<String>, harbor_id: uuid::Uuid) -> Self {
        Self {
            bucket_name: bucket_name.into(),
            harbor_id,
            source_prefix: None,
            r#type: "harbor_bucket".into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `source_prefix`.
    #[must_use]
    pub fn source_prefix(mut self, source_prefix: impl Into<String>) -> Self {
        self.source_prefix = Some(source_prefix.into());
        self
    }
}
