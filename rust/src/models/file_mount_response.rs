// this file is @generated
use serde::{Deserialize, Serialize};

use super::file_mount_source_response::FileMountSourceResponse;

/// A single file-mount entry returned as part of the CRD GET response.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct FileMountResponse {
    /// Octal file mode, e.g. `"0644"`. `None` means the platform default will
    /// be used (`0644` for inline, `0400` for secret-backed).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub mode: Option<String>,

    /// Absolute filesystem path inside the container.
    pub mount_path: String,

    pub source: FileMountSourceResponse,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FileMountResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(mount_path: impl Into<String>, source: FileMountSourceResponse) -> Self {
        Self {
            mode: None,
            mount_path: mount_path.into(),
            source,
            extra: serde_json::Map::new(),
        }
    }
}
