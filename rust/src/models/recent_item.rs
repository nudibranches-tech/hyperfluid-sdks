// this file is @generated
use super::inventory_kind::InventoryKind;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RecentItem {
    pub at: chrono::DateTime<chrono::Utc>,

    pub harbor_id: Option<uuid::Uuid>,

    pub id: String,

    pub kind: InventoryKind,

    pub name: String,

    pub slug: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RecentItem {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        at: chrono::DateTime<chrono::Utc>,
        id: impl Into<String>,
        kind: impl Into<InventoryKind>,
        name: impl Into<String>,
    ) -> Self {
        Self {
            at,
            harbor_id: None,
            id: id.into(),
            kind: kind.into(),
            name: name.into(),
            slug: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RecentItem {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("at")?;
        let field_1 = fields.optional("harbor_id")?;
        let field_2 = fields.required("id")?;
        let field_3 = fields.required("kind")?;
        let field_4 = fields.required("name")?;
        let field_5 = fields.optional("slug")?;
        let rest = fields.rest()?;
        Ok(Self {
            at: field_0,
            harbor_id: field_1,
            id: field_2,
            kind: field_3,
            name: field_4,
            slug: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RecentItem {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("at", &self.at)?;
        crate::models::codec::put_some(out, "harbor_id", &self.harbor_id)?;
        out.put("id", &self.id)?;
        out.put("kind", &self.kind)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "slug", &self.slug)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RecentItem {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RecentItem {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
