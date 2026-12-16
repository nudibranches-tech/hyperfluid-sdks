// this file is @generated
use super::{inventory_kind::InventoryKind, inventory_status::InventoryStatus};

/// A resource that is failing, or has been in progress for too long.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AttentionItem {
    pub harbor_id: Option<uuid::Uuid>,

    pub id: String,

    pub kind: InventoryKind,

    pub name: String,

    pub phase: Option<String>,

    /// When the current phase began; absent where the source does not record it and the resource is past creation.
    pub since: Option<chrono::DateTime<chrono::Utc>>,

    pub slug: Option<String>,

    pub status: InventoryStatus,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AttentionItem {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        id: impl Into<String>,
        kind: impl Into<InventoryKind>,
        name: impl Into<String>,
        status: impl Into<InventoryStatus>,
    ) -> Self {
        Self {
            harbor_id: None,
            id: id.into(),
            kind: kind.into(),
            name: name.into(),
            phase: None,
            since: None,
            slug: None,
            status: status.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AttentionItem {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("harbor_id")?;
        let field_1 = fields.required("id")?;
        let field_2 = fields.required("kind")?;
        let field_3 = fields.required("name")?;
        let field_4 = fields.optional("phase")?;
        let field_5 = fields.optional("since")?;
        let field_6 = fields.optional("slug")?;
        let field_7 = fields.required("status")?;
        let rest = fields.rest()?;
        Ok(Self {
            harbor_id: field_0,
            id: field_1,
            kind: field_2,
            name: field_3,
            phase: field_4,
            since: field_5,
            slug: field_6,
            status: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AttentionItem {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "harbor_id", &self.harbor_id)?;
        out.put("id", &self.id)?;
        out.put("kind", &self.kind)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "phase", &self.phase)?;
        crate::models::codec::put_some(out, "since", &self.since)?;
        crate::models::codec::put_some(out, "slug", &self.slug)?;
        out.put("status", &self.status)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AttentionItem {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AttentionItem {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
