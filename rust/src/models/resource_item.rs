// this file is @generated
use super::{inventory_kind::InventoryKind, inventory_status::InventoryStatus};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ResourceItem {
    pub created_at: Option<chrono::DateTime<chrono::Utc>>,

    pub harbor_id: Option<uuid::Uuid>,

    pub id: String,

    pub kind: InventoryKind,

    pub name: String,

    pub owner_is_me: bool,

    pub phase: Option<String>,

    pub slug: Option<String>,

    pub status: InventoryStatus,

    pub updated_at: Option<chrono::DateTime<chrono::Utc>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ResourceItem {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        id: impl Into<String>,
        kind: impl Into<InventoryKind>,
        name: impl Into<String>,
        owner_is_me: bool,
        status: impl Into<InventoryStatus>,
    ) -> Self {
        Self {
            created_at: None,
            harbor_id: None,
            id: id.into(),
            kind: kind.into(),
            name: name.into(),
            owner_is_me,
            phase: None,
            slug: None,
            status: status.into(),
            updated_at: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ResourceItem {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("created_at")?;
        let field_1 = fields.optional("harbor_id")?;
        let field_2 = fields.required("id")?;
        let field_3 = fields.required("kind")?;
        let field_4 = fields.required("name")?;
        let field_5 = fields.required("owner_is_me")?;
        let field_6 = fields.optional("phase")?;
        let field_7 = fields.optional("slug")?;
        let field_8 = fields.required("status")?;
        let field_9 = fields.optional("updated_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            created_at: field_0,
            harbor_id: field_1,
            id: field_2,
            kind: field_3,
            name: field_4,
            owner_is_me: field_5,
            phase: field_6,
            slug: field_7,
            status: field_8,
            updated_at: field_9,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ResourceItem {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "harbor_id", &self.harbor_id)?;
        out.put("id", &self.id)?;
        out.put("kind", &self.kind)?;
        out.put("name", &self.name)?;
        out.put("owner_is_me", &self.owner_is_me)?;
        crate::models::codec::put_some(out, "phase", &self.phase)?;
        crate::models::codec::put_some(out, "slug", &self.slug)?;
        out.put("status", &self.status)?;
        crate::models::codec::put_some(out, "updated_at", &self.updated_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ResourceItem {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ResourceItem {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
