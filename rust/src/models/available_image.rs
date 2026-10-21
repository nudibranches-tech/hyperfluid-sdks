// this file is @generated
use serde::{Deserialize, Serialize};

use super::resolved_image::ResolvedImage;

/// A changed entry a check found and did not roll out, because the source
/// syncs manually or the organization turned automatic sync off.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AvailableImage {
    #[serde(rename = "commitAuthor", skip_serializing_if = "Option::is_none")]
    pub commit_author: Option<String>,

    #[serde(rename = "commitMessage", skip_serializing_if = "Option::is_none")]
    pub commit_message: Option<String>,

    /// sha256 of the entry, as in `entryHash`.
    #[serde(rename = "entryHash")]
    pub entry_hash: String,

    /// First check that found this entry (RFC 3339).
    #[serde(rename = "foundAt")]
    pub found_at: String,

    pub image: ResolvedImage,

    /// Branch name, or the tag the pattern selected.
    #[serde(rename = "resolvedRef")]
    pub resolved_ref: String,

    /// Commit the entry was read at.
    pub revision: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AvailableImage {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        entry_hash: impl Into<String>,
        found_at: impl Into<String>,
        image: ResolvedImage,
        resolved_ref: impl Into<String>,
        revision: impl Into<String>,
    ) -> Self {
        Self {
            commit_author: None,
            commit_message: None,
            entry_hash: entry_hash.into(),
            found_at: found_at.into(),
            image,
            resolved_ref: resolved_ref.into(),
            revision: revision.into(),
            extra: serde_json::Map::new(),
        }
    }
}
