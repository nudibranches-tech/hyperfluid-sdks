// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct WriteFileRequest {
    /// Hash the client loaded. The write is rejected with 409 if the on-disk file
    /// has diverged since (the agent or terminal edited it). Omit to force-write.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub base_hash: Option<String>,

    pub content: String,

    pub path: String,

    /// Clone directory of the repository `path` is relative to. Absent = the
    /// primary repository.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub repo: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl WriteFileRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(content: impl Into<String>, path: impl Into<String>) -> Self {
        Self {
            base_hash: None,
            content: content.into(),
            path: path.into(),
            repo: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `base_hash`.
    #[must_use]
    pub fn base_hash(mut self, base_hash: impl Into<String>) -> Self {
        self.base_hash = Some(base_hash.into());
        self
    }

    /// Sets `repo`.
    #[must_use]
    pub fn repo(mut self, repo: impl Into<String>) -> Self {
        self.repo = Some(repo.into());
        self
    }
}
