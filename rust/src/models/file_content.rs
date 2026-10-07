// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct FileContent {
    /// UTF-8 content. Empty for binary, too-large, missing, or non-regular files.
    pub content: String,

    /// True when the file may be edited in-browser (regular + UTF-8 + within the
    /// editable size cap).
    pub editable: bool,

    /// sha256 of the on-disk bytes — the autosave precondition token. Empty when
    /// the file does not exist.
    pub hash: String,

    pub path: String,

    /// Why the file is view-only / unavailable when `editable` is false:
    /// `missing` | `directory` | `binary` | `too_large`. `None` when editable.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub reason: Option<String>,

    /// File size in bytes (0 when missing).
    pub size: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FileContent {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        content: impl Into<String>,
        editable: bool,
        hash: impl Into<String>,
        path: impl Into<String>,
        size: i64,
    ) -> Self {
        Self {
            content: content.into(),
            editable,
            hash: hash.into(),
            path: path.into(),
            reason: None,
            size,
            extra: serde_json::Map::new(),
        }
    }
}
