// this file is @generated
use super::{
    change::Change, change_summary::ChangeSummary, coverage::Coverage, node::Node,
    release_summary::ReleaseSummary, team::Team,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ProductView {
    /// The live Changes (drafts and in review), then the last 20 merged.
    pub changes: Vec<Change>,

    pub coverage: Coverage,

    pub my_draft: Option<ChangeSummary>,

    /// The owner group is gone: approve, merge, release and pin refuse.
    pub needs_owner: bool,

    /// A steward was required and its group is gone.
    pub needs_steward: bool,

    pub owner: Option<Team>,

    pub parts: Vec<Node>,

    /// The ancestors, the root first.
    pub path: Vec<Node>,

    pub product: Node,

    pub release_in_progress: Option<ReleaseSummary>,

    /// The last 20 releases.
    pub releases: Vec<ReleaseSummary>,

    pub steward: Option<Team>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ProductView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        changes: Vec<Change>,
        coverage: Coverage,
        needs_owner: bool,
        needs_steward: bool,
        parts: Vec<Node>,
        path: Vec<Node>,
        product: Node,
        releases: Vec<ReleaseSummary>,
    ) -> Self {
        Self {
            changes,
            coverage,
            my_draft: None,
            needs_owner,
            needs_steward,
            owner: None,
            parts,
            path,
            product,
            release_in_progress: None,
            releases,
            steward: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ProductView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("changes")?;
        let field_1 = fields.required("coverage")?;
        let field_2 = fields.optional("my_draft")?;
        let field_3 = fields.required("needs_owner")?;
        let field_4 = fields.required("needs_steward")?;
        let field_5 = fields.optional("owner")?;
        let field_6 = fields.required("parts")?;
        let field_7 = fields.required("path")?;
        let field_8 = fields.required("product")?;
        let field_9 = fields.optional("release_in_progress")?;
        let field_10 = fields.required("releases")?;
        let field_11 = fields.optional("steward")?;
        let rest = fields.rest()?;
        Ok(Self {
            changes: field_0,
            coverage: field_1,
            my_draft: field_2,
            needs_owner: field_3,
            needs_steward: field_4,
            owner: field_5,
            parts: field_6,
            path: field_7,
            product: field_8,
            release_in_progress: field_9,
            releases: field_10,
            steward: field_11,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ProductView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("changes", &self.changes)?;
        out.put("coverage", &self.coverage)?;
        crate::models::codec::put_some(out, "my_draft", &self.my_draft)?;
        out.put("needs_owner", &self.needs_owner)?;
        out.put("needs_steward", &self.needs_steward)?;
        crate::models::codec::put_some(out, "owner", &self.owner)?;
        out.put("parts", &self.parts)?;
        out.put("path", &self.path)?;
        out.put("product", &self.product)?;
        crate::models::codec::put_some(out, "release_in_progress", &self.release_in_progress)?;
        out.put("releases", &self.releases)?;
        crate::models::codec::put_some(out, "steward", &self.steward)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ProductView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ProductView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
