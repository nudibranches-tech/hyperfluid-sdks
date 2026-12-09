// this file is @generated
use super::{coverage::Coverage, pinned_release::PinnedRelease, team::Team};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ProductSummary {
    pub coverage: Coverage,

    pub id: uuid::Uuid,

    pub name: String,

    pub needs_owner: bool,

    /// The Changes still in progress: drafts, Changes in review, and applied Changes whose code
    /// Production does not run yet.
    pub open_work: i32,

    pub owner: Option<Team>,

    /// The group the product sits in; absent at the root.
    pub parent_id: Option<uuid::Uuid>,

    pub production: Option<PinnedRelease>,

    pub production_release: Option<i32>,

    pub slug: String,

    pub staging: Option<PinnedRelease>,

    pub staging_release: Option<i32>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ProductSummary {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        coverage: Coverage,
        id: uuid::Uuid,
        name: impl Into<String>,
        needs_owner: bool,
        open_work: i32,
        slug: impl Into<String>,
    ) -> Self {
        Self {
            coverage,
            id,
            name: name.into(),
            needs_owner,
            open_work,
            owner: None,
            parent_id: None,
            production: None,
            production_release: None,
            slug: slug.into(),
            staging: None,
            staging_release: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ProductSummary {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("coverage")?;
        let field_1 = fields.required("id")?;
        let field_2 = fields.required("name")?;
        let field_3 = fields.required("needs_owner")?;
        let field_4 = fields.required("open_work")?;
        let field_5 = fields.optional("owner")?;
        let field_6 = fields.optional("parent_id")?;
        let field_7 = fields.optional("production")?;
        let field_8 = fields.optional("production_release")?;
        let field_9 = fields.required("slug")?;
        let field_10 = fields.optional("staging")?;
        let field_11 = fields.optional("staging_release")?;
        let rest = fields.rest()?;
        Ok(Self {
            coverage: field_0,
            id: field_1,
            name: field_2,
            needs_owner: field_3,
            open_work: field_4,
            owner: field_5,
            parent_id: field_6,
            production: field_7,
            production_release: field_8,
            slug: field_9,
            staging: field_10,
            staging_release: field_11,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ProductSummary {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("coverage", &self.coverage)?;
        out.put("id", &self.id)?;
        out.put("name", &self.name)?;
        out.put("needs_owner", &self.needs_owner)?;
        out.put("open_work", &self.open_work)?;
        crate::models::codec::put_some(out, "owner", &self.owner)?;
        crate::models::codec::put_some(out, "parent_id", &self.parent_id)?;
        crate::models::codec::put_some(out, "production", &self.production)?;
        crate::models::codec::put_some(out, "production_release", &self.production_release)?;
        out.put("slug", &self.slug)?;
        crate::models::codec::put_some(out, "staging", &self.staging)?;
        crate::models::codec::put_some(out, "staging_release", &self.staging_release)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ProductSummary {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ProductSummary {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
