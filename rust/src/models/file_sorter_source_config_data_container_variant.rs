// this file is @generated
use serde::{Deserialize, Serialize};

/// Legacy path: resolve via DataContainerBucket UUID.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct FileSorterSourceConfigDataContainerVariant {
    /// Data Container ID for the source bucket (DataDock is resolved automatically)
    pub data_container_id: uuid::Uuid,

    /// Optional folder prefix within the bucket
    #[serde(skip_serializing_if = "Option::is_none")]
    pub folder_prefix: Option<String>,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FileSorterSourceConfigDataContainerVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data_container_id: uuid::Uuid) -> Self {
        Self {
            data_container_id,
            folder_prefix: None,
            r#type: "data_container".into(),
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
