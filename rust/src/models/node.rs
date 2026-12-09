// this file is @generated
use super::{node_kind::NodeKind, part_kind::PartKind, release_mode::ReleaseMode};

/// A node of the Tree as stored. The fields of the other kinds are absent.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct Node {
    pub created_at: chrono::DateTime<chrono::Utc>,

    pub created_by: uuid::Uuid,

    /// The harbor of the catalog the node belongs to (ADR-0060 D12).
    pub harbor_id: uuid::Uuid,

    pub id: uuid::Uuid,

    /// Product: the commit of `main` the index was last built from.
    pub indexed_sha: Option<String>,

    pub kind: NodeKind,

    pub main_branch: Option<String>,

    pub name: String,

    pub organization_id: uuid::Uuid,

    pub owner_group_id: Option<uuid::Uuid>,

    pub parent_id: Option<uuid::Uuid>,

    pub part_kind: Option<PartKind>,

    /// Part: its directory in the repository.
    pub part_path: Option<String>,

    pub release_mode: Option<ReleaseMode>,

    /// Product: the repository, created with the forge.
    pub repo_name: Option<String>,

    /// Product: where the product sits in its repository (a monorepo has several).
    pub repo_path: Option<String>,

    pub slug: String,

    pub spec_hash: Option<String>,

    /// Product: the version of the Spec at the head; 0 before the first merge.
    pub spec_version: i32,

    /// A group has none.
    pub steward_group_id: Option<uuid::Uuid>,

    /// Once a steward was set, technical and code approvals never fall back to the owner.
    pub steward_required: bool,

    /// Product: the template it was created from; absent when it started from no template.
    pub template: Option<String>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl Node {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        created_by: uuid::Uuid,
        harbor_id: uuid::Uuid,
        id: uuid::Uuid,
        kind: impl Into<NodeKind>,
        name: impl Into<String>,
        organization_id: uuid::Uuid,
        slug: impl Into<String>,
        spec_version: i32,
        steward_required: bool,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            created_at,
            created_by,
            harbor_id,
            id,
            indexed_sha: None,
            kind: kind.into(),
            main_branch: None,
            name: name.into(),
            organization_id,
            owner_group_id: None,
            parent_id: None,
            part_kind: None,
            part_path: None,
            release_mode: None,
            repo_name: None,
            repo_path: None,
            slug: slug.into(),
            spec_hash: None,
            spec_version,
            steward_group_id: None,
            steward_required,
            template: None,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for Node {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("created_at")?;
        let field_1 = fields.required("created_by")?;
        let field_2 = fields.required("harbor_id")?;
        let field_3 = fields.required("id")?;
        let field_4 = fields.optional("indexed_sha")?;
        let field_5 = fields.required("kind")?;
        let field_6 = fields.optional("main_branch")?;
        let field_7 = fields.required("name")?;
        let field_8 = fields.required("organization_id")?;
        let field_9 = fields.optional("owner_group_id")?;
        let field_10 = fields.optional("parent_id")?;
        let field_11 = fields.optional("part_kind")?;
        let field_12 = fields.optional("part_path")?;
        let field_13 = fields.optional("release_mode")?;
        let field_14 = fields.optional("repo_name")?;
        let field_15 = fields.optional("repo_path")?;
        let field_16 = fields.required("slug")?;
        let field_17 = fields.optional("spec_hash")?;
        let field_18 = fields.required("spec_version")?;
        let field_19 = fields.optional("steward_group_id")?;
        let field_20 = fields.required("steward_required")?;
        let field_21 = fields.optional("template")?;
        let field_22 = fields.required("updated_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            created_at: field_0,
            created_by: field_1,
            harbor_id: field_2,
            id: field_3,
            indexed_sha: field_4,
            kind: field_5,
            main_branch: field_6,
            name: field_7,
            organization_id: field_8,
            owner_group_id: field_9,
            parent_id: field_10,
            part_kind: field_11,
            part_path: field_12,
            release_mode: field_13,
            repo_name: field_14,
            repo_path: field_15,
            slug: field_16,
            spec_hash: field_17,
            spec_version: field_18,
            steward_group_id: field_19,
            steward_required: field_20,
            template: field_21,
            updated_at: field_22,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for Node {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("created_at", &self.created_at)?;
        out.put("created_by", &self.created_by)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "indexed_sha", &self.indexed_sha)?;
        out.put("kind", &self.kind)?;
        crate::models::codec::put_some(out, "main_branch", &self.main_branch)?;
        out.put("name", &self.name)?;
        out.put("organization_id", &self.organization_id)?;
        crate::models::codec::put_some(out, "owner_group_id", &self.owner_group_id)?;
        crate::models::codec::put_some(out, "parent_id", &self.parent_id)?;
        crate::models::codec::put_some(out, "part_kind", &self.part_kind)?;
        crate::models::codec::put_some(out, "part_path", &self.part_path)?;
        crate::models::codec::put_some(out, "release_mode", &self.release_mode)?;
        crate::models::codec::put_some(out, "repo_name", &self.repo_name)?;
        crate::models::codec::put_some(out, "repo_path", &self.repo_path)?;
        out.put("slug", &self.slug)?;
        crate::models::codec::put_some(out, "spec_hash", &self.spec_hash)?;
        out.put("spec_version", &self.spec_version)?;
        crate::models::codec::put_some(out, "steward_group_id", &self.steward_group_id)?;
        out.put("steward_required", &self.steward_required)?;
        crate::models::codec::put_some(out, "template", &self.template)?;
        out.put("updated_at", &self.updated_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for Node {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for Node {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
