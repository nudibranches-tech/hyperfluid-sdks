// this file is @generated
use serde::{Deserialize, Serialize};

use super::git_file_status::GitFileStatus;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct GitDiff {
    /// True when the working tree has no changes.
    pub clean: bool,

    /// Full `git diff` (unstaged working-tree changes), capped.
    pub diff: String,

    pub files: Vec<GitFileStatus>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl GitDiff {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(clean: bool, diff: impl Into<String>, files: Vec<GitFileStatus>) -> Self {
        Self {
            clean,
            diff: diff.into(),
            files,
            extra: serde_json::Map::new(),
        }
    }
}
