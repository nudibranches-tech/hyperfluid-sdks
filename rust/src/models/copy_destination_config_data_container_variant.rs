// this file is @generated
use serde::{Deserialize, Serialize};

/// Legacy path: resolve via DataContainerBucket UUID.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CopyDestinationConfigDataContainerVariant {
    /// Data Container ID for the destination bucket (DataDock is resolved automatically)
    pub data_container_id: uuid::Uuid,

    /// Optional prefix path within the destination bucket
    #[serde(skip_serializing_if = "Option::is_none")]
    pub destination_prefix: Option<String>,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CopyDestinationConfigDataContainerVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data_container_id: uuid::Uuid) -> Self {
        Self {
            data_container_id,
            destination_prefix: None,
            r#type: "data_container".into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `destination_prefix`.
    #[must_use]
    pub fn destination_prefix(mut self, destination_prefix: impl Into<String>) -> Self {
        self.destination_prefix = Some(destination_prefix.into());
        self
    }
}
