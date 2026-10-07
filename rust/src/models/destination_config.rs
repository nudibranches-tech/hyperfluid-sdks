// this file is @generated
use serde::{Deserialize, Serialize};

/// Configuration for a FileRouter destination
/// Allows routing to different Data Docks with specific prefixes
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct DestinationConfig {
    /// UUID of the bucket Data Container within the destination data dock
    pub bucket_id: uuid::Uuid,

    /// UUID of the destination Data Dock (S3)
    pub data_dock_id: uuid::Uuid,

    /// Prefix path within the destination bucket (e.g., "invoices/processed/")
    pub prefix: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DestinationConfig {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(bucket_id: uuid::Uuid, data_dock_id: uuid::Uuid, prefix: impl Into<String>) -> Self {
        Self {
            bucket_id,
            data_dock_id,
            prefix: prefix.into(),
            extra: serde_json::Map::new(),
        }
    }
}
