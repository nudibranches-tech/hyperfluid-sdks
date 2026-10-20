// this file is @generated
use serde::{Deserialize, Serialize};

/// Image a Git source resolved, after merging the file's `[defaults.image]`.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ResolvedImage {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub digest: Option<String>,

    /// Secret Manager name of the `oci_registry_config` secret to pull with.
    #[serde(rename = "pullSecret", skip_serializing_if = "Option::is_none")]
    pub pull_secret: Option<String>,

    pub repository: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub tag: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ResolvedImage {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(repository: impl Into<String>) -> Self {
        Self {
            digest: None,
            pull_secret: None,
            repository: repository.into(),
            tag: None,
            extra: serde_json::Map::new(),
        }
    }
}
