// this file is @generated
use super::{
    atlas_entry_kind::AtlasEntryKind, atlas_status::AtlasStatus, atlas_visibility::AtlasVisibility,
};

#[derive(Clone, Debug, PartialEq)]
pub struct AtlasSaveEntry {
    pub body: Option<String>,

    pub doc_id: Option<String>,

    pub doc_ids: Option<Vec<String>>,

    pub expected_revision: i64,

    pub kind: AtlasEntryKind,

    pub section_id: Option<String>,

    pub status: Option<AtlasStatus>,

    pub title: Option<String>,

    pub visibility: Option<AtlasVisibility>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AtlasSaveEntry {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(expected_revision: i64, kind: impl Into<AtlasEntryKind>) -> Self {
        Self {
            body: None,
            doc_id: None,
            doc_ids: None,
            expected_revision,
            kind: kind.into(),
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

impl crate::models::codec::Decode for AtlasSaveEntry {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("body")?;
        let field_1 = fields.optional("doc_id")?;
        let field_2 = fields.optional("doc_ids")?;
        let field_3 = fields.required("expected_revision")?;
        let field_4 = fields.required("kind")?;
        let field_5 = fields.optional("section_id")?;
        let field_6 = fields.optional("status")?;
        let field_7 = fields.optional("title")?;
        let field_8 = fields.optional("visibility")?;
        let rest = fields.rest()?;
        Ok(Self {
            body: field_0,
            doc_id: field_1,
            doc_ids: field_2,
            expected_revision: field_3,
            kind: field_4,
            section_id: field_5,
            status: field_6,
            title: field_7,
            visibility: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AtlasSaveEntry {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "body", &self.body)?;
        crate::models::codec::put_some(out, "doc_id", &self.doc_id)?;
        crate::models::codec::put_some(out, "doc_ids", &self.doc_ids)?;
        out.put("expected_revision", &self.expected_revision)?;
        out.put("kind", &self.kind)?;
        crate::models::codec::put_some(out, "section_id", &self.section_id)?;
        crate::models::codec::put_some(out, "status", &self.status)?;
        crate::models::codec::put_some(out, "title", &self.title)?;
        crate::models::codec::put_some(out, "visibility", &self.visibility)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AtlasSaveEntry {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AtlasSaveEntry {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
