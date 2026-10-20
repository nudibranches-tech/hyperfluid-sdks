// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct ArchiveExportRequest {
    /// Staging bucket the exported archive is written to (same Harbor).
    pub destination_bucket_name: String,

    pub destination_file_name: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub destination_file_path: Option<String>,

    /// Prefix filtering which objects are included in the archive.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub prefix: Option<String>,

    /// Whether to strip the prefix from paths inside the archive.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub strip_prefix: Option<bool>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ArchiveExportRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        destination_bucket_name: impl Into<String>,
        destination_file_name: impl Into<String>,
    ) -> Self {
        Self {
            destination_bucket_name: destination_bucket_name.into(),
            destination_file_name: destination_file_name.into(),
            destination_file_path: None,
            prefix: None,
            strip_prefix: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `destination_file_path`.
    #[must_use]
    pub fn destination_file_path(mut self, destination_file_path: impl Into<String>) -> Self {
        self.destination_file_path = Some(destination_file_path.into());
        self
    }

    /// Sets `prefix`.
    #[must_use]
    pub fn prefix(mut self, prefix: impl Into<String>) -> Self {
        self.prefix = Some(prefix.into());
        self
    }

    /// Sets `strip_prefix`.
    #[must_use]
    pub fn strip_prefix(mut self, strip_prefix: impl Into<bool>) -> Self {
        self.strip_prefix = Some(strip_prefix.into());
        self
    }
}
