// this file is @generated
use serde::{Deserialize, Serialize};

use super::deduping_strategy::DedupingStrategy;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct ArchiveImportRequest {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub deduping_strategy: Option<DedupingStrategy>,

    /// Staging bucket the archive was uploaded to (from prepare).
    pub destination_bucket_name: String,

    /// Full path to the uploaded archive (from the prepare response).
    pub file_path: String,

    /// Optional prefix files are extracted under in the target bucket.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub prefix: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ArchiveImportRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(destination_bucket_name: impl Into<String>, file_path: impl Into<String>) -> Self {
        Self {
            deduping_strategy: None,
            destination_bucket_name: destination_bucket_name.into(),
            file_path: file_path.into(),
            prefix: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `deduping_strategy`.
    #[must_use]
    pub fn deduping_strategy(mut self, deduping_strategy: impl Into<DedupingStrategy>) -> Self {
        self.deduping_strategy = Some(deduping_strategy.into());
        self
    }

    /// Sets `prefix`.
    #[must_use]
    pub fn prefix(mut self, prefix: impl Into<String>) -> Self {
        self.prefix = Some(prefix.into());
        self
    }
}
