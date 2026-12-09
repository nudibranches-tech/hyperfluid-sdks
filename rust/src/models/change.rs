// this file is @generated
use super::{change_kind::ChangeKind, change_status::ChangeStatus};

/// A Change: a branch of the product's repository, `openspec/changes/<slug>/` for its Spec side.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct Change {
    pub author_id: uuid::Uuid,

    /// The commit of `main` the branch started from, or was last brought up to date with.
    pub base_sha: String,

    pub branch: String,

    pub closed_at: Option<chrono::DateTime<chrono::Utc>>,

    pub closed_by: Option<uuid::Uuid>,

    /// The author and everyone who wrote to the branch or edited its Plan.
    pub contributors: Vec<uuid::Uuid>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub head_sha: String,

    pub id: uuid::Uuid,

    pub kind: ChangeKind,

    pub merged_at: Option<chrono::DateTime<chrono::Utc>>,

    pub merged_by: Option<uuid::Uuid>,

    /// The commit that became `main` when the Change merged.
    pub merged_sha: Option<String>,

    pub merged_version: Option<i32>,

    pub number: i32,

    /// The forge's page for the Change.
    pub pr_url: Option<String>,

    pub product_id: uuid::Uuid,

    pub slug: String,

    pub status: ChangeStatus,

    pub submitted_at: Option<chrono::DateTime<chrono::Utc>>,

    /// Who submitted it for review, and when; cleared when it is withdrawn.
    pub submitted_by: Option<uuid::Uuid>,

    pub title: String,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    pub why: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl Change {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        author_id: uuid::Uuid,
        base_sha: impl Into<String>,
        branch: impl Into<String>,
        contributors: Vec<uuid::Uuid>,
        created_at: chrono::DateTime<chrono::Utc>,
        head_sha: impl Into<String>,
        id: uuid::Uuid,
        kind: impl Into<ChangeKind>,
        number: i32,
        product_id: uuid::Uuid,
        slug: impl Into<String>,
        status: impl Into<ChangeStatus>,
        title: impl Into<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
        why: impl Into<String>,
    ) -> Self {
        Self {
            author_id,
            base_sha: base_sha.into(),
            branch: branch.into(),
            closed_at: None,
            closed_by: None,
            contributors,
            created_at,
            head_sha: head_sha.into(),
            id,
            kind: kind.into(),
            merged_at: None,
            merged_by: None,
            merged_sha: None,
            merged_version: None,
            number,
            pr_url: None,
            product_id,
            slug: slug.into(),
            status: status.into(),
            submitted_at: None,
            submitted_by: None,
            title: title.into(),
            updated_at,
            why: why.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for Change {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("author_id")?;
        let field_1 = fields.required("base_sha")?;
        let field_2 = fields.required("branch")?;
        let field_3 = fields.optional("closed_at")?;
        let field_4 = fields.optional("closed_by")?;
        let field_5 = fields.required("contributors")?;
        let field_6 = fields.required("created_at")?;
        let field_7 = fields.required("head_sha")?;
        let field_8 = fields.required("id")?;
        let field_9 = fields.required("kind")?;
        let field_10 = fields.optional("merged_at")?;
        let field_11 = fields.optional("merged_by")?;
        let field_12 = fields.optional("merged_sha")?;
        let field_13 = fields.optional("merged_version")?;
        let field_14 = fields.required("number")?;
        let field_15 = fields.optional("pr_url")?;
        let field_16 = fields.required("product_id")?;
        let field_17 = fields.required("slug")?;
        let field_18 = fields.required("status")?;
        let field_19 = fields.optional("submitted_at")?;
        let field_20 = fields.optional("submitted_by")?;
        let field_21 = fields.required("title")?;
        let field_22 = fields.required("updated_at")?;
        let field_23 = fields.required("why")?;
        let rest = fields.rest()?;
        Ok(Self {
            author_id: field_0,
            base_sha: field_1,
            branch: field_2,
            closed_at: field_3,
            closed_by: field_4,
            contributors: field_5,
            created_at: field_6,
            head_sha: field_7,
            id: field_8,
            kind: field_9,
            merged_at: field_10,
            merged_by: field_11,
            merged_sha: field_12,
            merged_version: field_13,
            number: field_14,
            pr_url: field_15,
            product_id: field_16,
            slug: field_17,
            status: field_18,
            submitted_at: field_19,
            submitted_by: field_20,
            title: field_21,
            updated_at: field_22,
            why: field_23,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for Change {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("author_id", &self.author_id)?;
        out.put("base_sha", &self.base_sha)?;
        out.put("branch", &self.branch)?;
        crate::models::codec::put_some(out, "closed_at", &self.closed_at)?;
        crate::models::codec::put_some(out, "closed_by", &self.closed_by)?;
        out.put("contributors", &self.contributors)?;
        out.put("created_at", &self.created_at)?;
        out.put("head_sha", &self.head_sha)?;
        out.put("id", &self.id)?;
        out.put("kind", &self.kind)?;
        crate::models::codec::put_some(out, "merged_at", &self.merged_at)?;
        crate::models::codec::put_some(out, "merged_by", &self.merged_by)?;
        crate::models::codec::put_some(out, "merged_sha", &self.merged_sha)?;
        crate::models::codec::put_some(out, "merged_version", &self.merged_version)?;
        out.put("number", &self.number)?;
        crate::models::codec::put_some(out, "pr_url", &self.pr_url)?;
        out.put("product_id", &self.product_id)?;
        out.put("slug", &self.slug)?;
        out.put("status", &self.status)?;
        crate::models::codec::put_some(out, "submitted_at", &self.submitted_at)?;
        crate::models::codec::put_some(out, "submitted_by", &self.submitted_by)?;
        out.put("title", &self.title)?;
        out.put("updated_at", &self.updated_at)?;
        out.put("why", &self.why)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for Change {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for Change {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
