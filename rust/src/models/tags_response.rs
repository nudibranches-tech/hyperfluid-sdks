// this file is @generated
use serde::{Deserialize, Serialize};

use super::tag_response::TagResponse;

/// Tags for a repository under a project the caller may pull from.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct TagsResponse {
    /// Full repository path `<org-slug>/<project-name>/<image>`.
    pub repository: String,

    pub tags: Vec<TagResponse>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TagsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(repository: impl Into<String>, tags: Vec<TagResponse>) -> Self {
        Self {
            repository: repository.into(),
            tags,
            extra: serde_json::Map::new(),
        }
    }
}
