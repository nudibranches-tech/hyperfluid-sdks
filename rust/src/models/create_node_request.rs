// this file is @generated
use super::{
    new_owner_team::NewOwnerTeam, node_kind::NodeKind, node_seed::NodeSeed, seed_from::SeedFrom,
};

/// Creates a group or a product; a part is declared in the repository, not created here.
#[derive(Clone, Debug, PartialEq)]
pub struct CreateNodeRequest {
    pub kind: NodeKind,

    pub name: String,

    pub new_owner_team: Option<Option<NewOwnerTeam>>,

    /// The team that owns it, one of the caller's. Exactly one of this and `new_owner_team`.
    pub owner_group_id: Option<Option<uuid::Uuid>>,

    /// The group to put it in; absent for the root.
    pub parent_id: Option<Option<uuid::Uuid>>,

    pub seed: Option<Option<NodeSeed>>,

    pub slug: String,

    pub start_from: Option<Option<SeedFrom>>,

    /// A product's steward; a group has none.
    pub steward_group_id: Option<Option<uuid::Uuid>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateNodeRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        kind: impl Into<NodeKind>,
        name: impl Into<String>,
        slug: impl Into<String>,
    ) -> Self {
        Self {
            kind: kind.into(),
            name: name.into(),
            new_owner_team: None,
            owner_group_id: None,
            parent_id: None,
            seed: None,
            slug: slug.into(),
            start_from: None,
            steward_group_id: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `new_owner_team`.
    #[must_use]
    pub fn new_owner_team(mut self, new_owner_team: impl Into<NewOwnerTeam>) -> Self {
        self.new_owner_team = Some(Some(new_owner_team.into()));
        self
    }

    /// Sends `new_owner_team` as `null`, clearing it.
    #[must_use]
    pub fn clear_new_owner_team(mut self) -> Self {
        self.new_owner_team = Some(None);
        self
    }

    /// Sets `owner_group_id`.
    #[must_use]
    pub fn owner_group_id(mut self, owner_group_id: impl Into<uuid::Uuid>) -> Self {
        self.owner_group_id = Some(Some(owner_group_id.into()));
        self
    }

    /// Sends `owner_group_id` as `null`, clearing it.
    #[must_use]
    pub fn clear_owner_group_id(mut self) -> Self {
        self.owner_group_id = Some(None);
        self
    }

    /// Sets `parent_id`.
    #[must_use]
    pub fn parent_id(mut self, parent_id: impl Into<uuid::Uuid>) -> Self {
        self.parent_id = Some(Some(parent_id.into()));
        self
    }

    /// Sends `parent_id` as `null`, clearing it.
    #[must_use]
    pub fn clear_parent_id(mut self) -> Self {
        self.parent_id = Some(None);
        self
    }

    /// Sets `seed`.
    #[must_use]
    pub fn seed(mut self, seed: impl Into<NodeSeed>) -> Self {
        self.seed = Some(Some(seed.into()));
        self
    }

    /// Sends `seed` as `null`, clearing it.
    #[must_use]
    pub fn clear_seed(mut self) -> Self {
        self.seed = Some(None);
        self
    }

    /// Sets `start_from`.
    #[must_use]
    pub fn start_from(mut self, start_from: impl Into<SeedFrom>) -> Self {
        self.start_from = Some(Some(start_from.into()));
        self
    }

    /// Sends `start_from` as `null`, clearing it.
    #[must_use]
    pub fn clear_start_from(mut self) -> Self {
        self.start_from = Some(None);
        self
    }

    /// Sets `steward_group_id`.
    #[must_use]
    pub fn steward_group_id(mut self, steward_group_id: impl Into<uuid::Uuid>) -> Self {
        self.steward_group_id = Some(Some(steward_group_id.into()));
        self
    }

    /// Sends `steward_group_id` as `null`, clearing it.
    #[must_use]
    pub fn clear_steward_group_id(mut self) -> Self {
        self.steward_group_id = Some(None);
        self
    }
}

impl crate::models::codec::Decode for CreateNodeRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("kind")?;
        let field_1 = fields.required("name")?;
        let field_2 = fields.nullable("new_owner_team")?;
        let field_3 = fields.nullable("owner_group_id")?;
        let field_4 = fields.nullable("parent_id")?;
        let field_5 = fields.nullable("seed")?;
        let field_6 = fields.required("slug")?;
        let field_7 = fields.nullable("start_from")?;
        let field_8 = fields.nullable("steward_group_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            kind: field_0,
            name: field_1,
            new_owner_team: field_2,
            owner_group_id: field_3,
            parent_id: field_4,
            seed: field_5,
            slug: field_6,
            start_from: field_7,
            steward_group_id: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateNodeRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("kind", &self.kind)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "new_owner_team", &self.new_owner_team)?;
        crate::models::codec::put_some(out, "owner_group_id", &self.owner_group_id)?;
        crate::models::codec::put_some(out, "parent_id", &self.parent_id)?;
        crate::models::codec::put_some(out, "seed", &self.seed)?;
        out.put("slug", &self.slug)?;
        crate::models::codec::put_some(out, "start_from", &self.start_from)?;
        crate::models::codec::put_some(out, "steward_group_id", &self.steward_group_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateNodeRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateNodeRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
