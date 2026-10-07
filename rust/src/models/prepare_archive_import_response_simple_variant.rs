// this file is @generated
use serde::{Deserialize, Serialize};

/// Simple single PUT upload for files below the multipart threshold.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct PrepareArchiveImportResponseSimpleVariant {
    pub file_path: String,

    pub upload_type: String,

    pub upload_url: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PrepareArchiveImportResponseSimpleVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(file_path: impl Into<String>, upload_url: impl Into<String>) -> Self {
        Self {
            file_path: file_path.into(),
            upload_type: "simple".into(),
            upload_url: upload_url.into(),
            extra: serde_json::Map::new(),
        }
    }
}
