// this file is @generated
use serde::{Deserialize, Serialize};

use super::file_mount_source_input::FileMountSourceInput;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct FileMountInput {
    /// Octal file mode as a string (e.g. `"0644"`, `"0400"`). Optional — the
    /// platform defaults to `0644` for inline files and `0400` for secret-backed
    /// files.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub mode: Option<String>,

    /// Absolute filesystem path inside the container, e.g.
    /// `/etc/nginx/conf.d/site.conf`. Must start with `/`.
    pub mount_path: String,

    pub source: FileMountSourceInput,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FileMountInput {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(mount_path: impl Into<String>, source: FileMountSourceInput) -> Self {
        Self {
            mode: None,
            mount_path: mount_path.into(),
            source,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `mode`.
    #[must_use]
    pub fn mode(mut self, mode: impl Into<String>) -> Self {
        self.mode = Some(mode.into());
        self
    }
}
