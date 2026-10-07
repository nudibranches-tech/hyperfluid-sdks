// this file is @generated
use serde::{Deserialize, Serialize};

use super::changelog_entry_response::ChangelogEntryResponse;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ListChangelogsResponse {
    /// Newest first.
    pub entries: Vec<ChangelogEntryResponse>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ListChangelogsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(entries: Vec<ChangelogEntryResponse>) -> Self {
        Self {
            entries,
            extra: serde_json::Map::new(),
        }
    }
}
