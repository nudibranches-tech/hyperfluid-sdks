// this file is @generated
use super::tagged_kind::TaggedKind;

/// A resource carrying one of the asked tags.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct TaggedResource {
    /// `null` for a kind that belongs to no environment (secrets).
    pub harbor_id: Option<uuid::Uuid>,

    /// The environment's slug, to build the resource's link without a second request.
    pub harbor_slug: Option<String>,

    pub id: String,

    pub kind: TaggedKind,

    pub name: String,

    /// The parent resource: the managed PostgreSQL of a user, the VM of a VM
    /// user, the data dock of a saved query.
    pub parent_id: Option<String>,

    /// A saved query with a schedule, which opens on its scheduled-query
    /// page; `false` for every other resource.
    pub scheduled: bool,

    pub slug: Option<String>,

    /// Every tag of the resource, in its stored order.
    pub tags: Vec<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TaggedResource {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        id: impl Into<String>,
        kind: impl Into<TaggedKind>,
        name: impl Into<String>,
        scheduled: bool,
        tags: Vec<String>,
    ) -> Self {
        Self {
            harbor_id: None,
            harbor_slug: None,
            id: id.into(),
            kind: kind.into(),
            name: name.into(),
            parent_id: None,
            scheduled,
            slug: None,
            tags,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for TaggedResource {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("harbor_id")?;
        let field_1 = fields.optional("harbor_slug")?;
        let field_2 = fields.required("id")?;
        let field_3 = fields.required("kind")?;
        let field_4 = fields.required("name")?;
        let field_5 = fields.optional("parent_id")?;
        let field_6 = fields.required("scheduled")?;
        let field_7 = fields.optional("slug")?;
        let field_8 = fields.required("tags")?;
        let rest = fields.rest()?;
        Ok(Self {
            harbor_id: field_0,
            harbor_slug: field_1,
            id: field_2,
            kind: field_3,
            name: field_4,
            parent_id: field_5,
            scheduled: field_6,
            slug: field_7,
            tags: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TaggedResource {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "harbor_id", &self.harbor_id)?;
        crate::models::codec::put_some(out, "harbor_slug", &self.harbor_slug)?;
        out.put("id", &self.id)?;
        out.put("kind", &self.kind)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "parent_id", &self.parent_id)?;
        out.put("scheduled", &self.scheduled)?;
        crate::models::codec::put_some(out, "slug", &self.slug)?;
        out.put("tags", &self.tags)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TaggedResource {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TaggedResource {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
