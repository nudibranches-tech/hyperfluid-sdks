// this file is @generated
use super::{
    atlas_entry_kind::AtlasEntryKind, atlas_status::AtlasStatus, atlas_visibility::AtlasVisibility,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AtlasEntry {
    pub body: Option<String>,

    pub doc_id: Option<String>,

    pub doc_ids: Option<Vec<String>>,

    pub expected_revision: i64,

    pub kind: AtlasEntryKind,

    pub section_id: Option<String>,

    pub status: Option<AtlasStatus>,

    pub title: Option<String>,

    pub visibility: Option<AtlasVisibility>,

    pub id: uuid::Uuid,

    pub owner_id: uuid::Uuid,

    pub revision: i64,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AtlasEntry {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        expected_revision: i64,
        kind: impl Into<AtlasEntryKind>,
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
            kind: kind.into(),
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

impl crate::models::codec::Decode for AtlasEntry {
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
        let field_9 = fields.required("id")?;
        let field_10 = fields.required("owner_id")?;
        let field_11 = fields.required("revision")?;
        let field_12 = fields.required("updated_at")?;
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
            id: field_9,
            owner_id: field_10,
            revision: field_11,
            updated_at: field_12,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AtlasEntry {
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
        out.put("id", &self.id)?;
        out.put("owner_id", &self.owner_id)?;
        out.put("revision", &self.revision)?;
        out.put("updated_at", &self.updated_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AtlasEntry {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AtlasEntry {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
