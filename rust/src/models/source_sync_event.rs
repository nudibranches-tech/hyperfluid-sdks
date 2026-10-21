// this file is @generated
use serde::{Deserialize, Serialize};

use super::source_sync_kind::SourceSyncKind;

/// One row of the sync history.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct SourceSyncEvent {
    /// How many consecutive checks reported this same event.
    pub attempts: i32,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub commit_author: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub commit_message: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub entry_hash: Option<String>,

    /// Why a `failed` or `warning` event was recorded.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub error: Option<String>,

    pub first_seen_at: chrono::DateTime<chrono::Utc>,

    pub id: uuid::Uuid,

    /// Image reference an `applied` event rolled out, or an `available` one
    /// found.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub image: Option<String>,

    pub kind: SourceSyncKind,

    pub last_seen_at: chrono::DateTime<chrono::Utc>,

    /// Image reference running before an `applied` event.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub previous_image: Option<String>,

    /// Commit the event is about, when there is one.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub revision: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SourceSyncEvent {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        attempts: i32,
        first_seen_at: chrono::DateTime<chrono::Utc>,
        id: uuid::Uuid,
        kind: SourceSyncKind,
        last_seen_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            attempts,
            commit_author: None,
            commit_message: None,
            entry_hash: None,
            error: None,
            first_seen_at,
            id,
            image: None,
            kind,
            last_seen_at,
            previous_image: None,
            revision: None,
            extra: serde_json::Map::new(),
        }
    }
}
