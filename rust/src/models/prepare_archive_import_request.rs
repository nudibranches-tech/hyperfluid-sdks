// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct PrepareArchiveImportRequest {
    /// Staging bucket the archive object is uploaded to (same Harbor).
    pub destination_bucket_name: String,

    /// The name of the archive file.
    pub destination_file_name: String,

    /// Optional path prefix within the staging bucket.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub destination_file_path: Option<String>,

    /// The size of the file in bytes — determines the upload strategy.
    pub file_size: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PrepareArchiveImportRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        destination_bucket_name: impl Into<String>,
        destination_file_name: impl Into<String>,
        file_size: i64,
    ) -> Self {
        Self {
            destination_bucket_name: destination_bucket_name.into(),
            destination_file_name: destination_file_name.into(),
            destination_file_path: None,
            file_size,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `destination_file_path`.
    #[must_use]
    pub fn destination_file_path(mut self, destination_file_path: impl Into<String>) -> Self {
        self.destination_file_path = Some(destination_file_path.into());
        self
    }
}
