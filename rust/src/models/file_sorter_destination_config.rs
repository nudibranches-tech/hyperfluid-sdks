// this file is @generated
use serde::{Deserialize, Serialize};

/// FileSorter destination configuration (S3 bucket for sorted files)
#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct FileSorterDestinationConfig {
    /// Base prefix for sorted files
    #[serde(skip_serializing_if = "Option::is_none")]
    pub base_prefix: Option<String>,

    /// Data Container ID for the destination bucket (null = use source bucket)
    #[serde(skip_serializing_if = "Option::is_none")]
    pub data_container_id: Option<uuid::Uuid>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FileSorterDestinationConfig {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            base_prefix: None,
            data_container_id: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `base_prefix`.
    #[must_use]
    pub fn base_prefix(mut self, base_prefix: impl Into<String>) -> Self {
        self.base_prefix = Some(base_prefix.into());
        self
    }

    /// Sets `data_container_id`.
    #[must_use]
    pub fn data_container_id(mut self, data_container_id: impl Into<uuid::Uuid>) -> Self {
        self.data_container_id = Some(data_container_id.into());
        self
    }
}
