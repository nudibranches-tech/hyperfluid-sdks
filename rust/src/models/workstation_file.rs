// this file is @generated
use serde::{Deserialize, Serialize};

/// One repo file surfaced by the read-only file finder. `path` is repo-relative
/// (the shape opencode's `/find/file` returns); `name` is the basename, derived
/// here so the frontend doesn't have to split paths.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct WorkstationFile {
    /// Basename, e.g. `main.rs`.
    pub name: String,

    /// Repo-relative path, e.g. `src/main.rs`.
    pub path: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl WorkstationFile {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>, path: impl Into<String>) -> Self {
        Self {
            name: name.into(),
            path: path.into(),
            extra: serde_json::Map::new(),
        }
    }
}
