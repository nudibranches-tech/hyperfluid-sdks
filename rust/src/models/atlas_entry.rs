// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    atlas_entry_kind::AtlasEntryKind, atlas_status::AtlasStatus, atlas_visibility::AtlasVisibility,
};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AtlasEntry {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub body: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub doc_id: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub doc_ids: Option<Vec<String>>,

    pub expected_revision: i64,

    pub kind: AtlasEntryKind,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub section_id: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub status: Option<AtlasStatus>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub title: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub visibility: Option<AtlasVisibility>,

    pub id: uuid::Uuid,

    pub owner_id: uuid::Uuid,

    pub revision: i64,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AtlasEntry {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        expected_revision: i64,
        kind: AtlasEntryKind,
        id: uuid::Uuid,
        owner_id: uuid::Uuid,
        revision: i64,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            body: None,
            doc_id: None,
            doc_ids: None,
            expected_revision,
            kind,
            section_id: None,
            status: None,
            title: None,
            visibility: None,
            id,
            owner_id,
            revision,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}
