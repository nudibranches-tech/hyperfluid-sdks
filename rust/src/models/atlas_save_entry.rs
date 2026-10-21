// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    atlas_entry_kind::AtlasEntryKind, atlas_status::AtlasStatus, atlas_visibility::AtlasVisibility,
};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct AtlasSaveEntry {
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

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AtlasSaveEntry {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(expected_revision: i64, kind: AtlasEntryKind) -> Self {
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
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `body`.
    #[must_use]
    pub fn body(mut self, body: impl Into<String>) -> Self {
        self.body = Some(body.into());
        self
    }

    /// Sets `doc_id`.
    #[must_use]
    pub fn doc_id(mut self, doc_id: impl Into<String>) -> Self {
        self.doc_id = Some(doc_id.into());
        self
    }

    /// Sets `doc_ids`.
    #[must_use]
    pub fn doc_ids(mut self, doc_ids: impl Into<Vec<String>>) -> Self {
        self.doc_ids = Some(doc_ids.into());
        self
    }

    /// Sets `section_id`.
    #[must_use]
    pub fn section_id(mut self, section_id: impl Into<String>) -> Self {
        self.section_id = Some(section_id.into());
        self
    }

    /// Sets `status`.
    #[must_use]
    pub fn status(mut self, status: impl Into<AtlasStatus>) -> Self {
        self.status = Some(status.into());
        self
    }

    /// Sets `title`.
    #[must_use]
    pub fn title(mut self, title: impl Into<String>) -> Self {
        self.title = Some(title.into());
        self
    }

    /// Sets `visibility`.
    #[must_use]
    pub fn visibility(mut self, visibility: impl Into<AtlasVisibility>) -> Self {
        self.visibility = Some(visibility.into());
        self
    }
}
