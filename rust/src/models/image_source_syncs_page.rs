// this file is @generated
use serde::{Deserialize, Serialize};

use super::source_sync_event::SourceSyncEvent;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ImageSourceSyncsPage {
    /// Newest first.
    pub items: Vec<SourceSyncEvent>,

    /// Pass back as `cursor` for the next page; absent on the last one.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub next_cursor: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ImageSourceSyncsPage {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(items: Vec<SourceSyncEvent>) -> Self {
        Self {
            items,
            next_cursor: None,
            extra: serde_json::Map::new(),
        }
    }
}
