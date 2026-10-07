// this file is @generated
use serde::{Deserialize, Serialize};

use super::atlas_entry::AtlasEntry;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AtlasWorkspace {
    /// Database user id, distinct from the authentication provider's subject.
    pub caller_id: uuid::Uuid,

    pub can_publish: bool,

    pub entries: Vec<AtlasEntry>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AtlasWorkspace {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(caller_id: uuid::Uuid, can_publish: bool, entries: Vec<AtlasEntry>) -> Self {
        Self {
            caller_id,
            can_publish,
            entries,
            extra: serde_json::Map::new(),
        }
    }
}
