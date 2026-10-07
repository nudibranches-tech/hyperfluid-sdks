// this file is @generated
use serde::{Deserialize, Serialize};

use super::atlas_save_entry::AtlasSaveEntry;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AtlasProcedureRevision {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub actor_id: Option<uuid::Uuid>,

    pub content: AtlasSaveEntry,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub revision: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AtlasProcedureRevision {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        content: AtlasSaveEntry,
        created_at: chrono::DateTime<chrono::Utc>,
        revision: i64,
    ) -> Self {
        Self {
            actor_id: None,
            content,
            created_at,
            revision,
            extra: serde_json::Map::new(),
        }
    }
}
