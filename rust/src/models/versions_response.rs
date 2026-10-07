// this file is @generated
use serde::{Deserialize, Serialize};

use super::version_entry::VersionEntry;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct VersionsResponse {
    pub versions: Vec<VersionEntry>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VersionsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(versions: Vec<VersionEntry>) -> Self {
        Self {
            versions,
            extra: serde_json::Map::new(),
        }
    }
}
